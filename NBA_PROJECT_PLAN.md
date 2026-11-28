# NBA Player Tracker – Project Plan

> Working name: **nba-tracker** (pick a better one later).
> Portfolio project built on the topics in `JavaNote.md`. Section references (§) point to that guide.
>
> 🎲 **Status: optional side project.** The main portfolio project is [`CAR_NEWS_TRACKER_PLAN.md`](CAR_NEWS_TRACKER_PLAN.md). Build this one for fun, after the car news tracker's MVP or alongside it, if you have time. Both projects use the same architecture (a scheduled import from outside sources, multiple users, follows), so most of what you learn carries over.

---

## 1. The Story (for your README and interviews)

> "I follow several NBA teams and players. Keeping up meant opening the NBA app every morning and going through box scores by hand, which took a lot of time. So I built a backend that downloads every game's stats each morning at 8:00 (Warsaw time), calculates effectiveness metrics, and gives each user a personal summary of the teams and players they follow."

Recruiters remember projects with a real reason behind them. Keep this story and the numbers (how much time it saves you).

---

## 2. Scope

### MVP (version 1)
- Every day at **08:00 Europe/Warsaw**, automatically import last night's games and player box scores.
- Store teams, players, games and per-game player stats in PostgreSQL.
- Calculate effectiveness metrics (section 5).
- **Users:** register, log in, follow any number of teams and players.
- **Personal daily summary:** "what happened last night" for the teams and players you follow.
- Player pages: last N games, season averages, trends.
- REST API documented with Swagger UI, running with `docker compose up`.

### Not in the MVP (later)
- Live in-game updates.
- Frontend (React), added after the API is solid.
- Email or push notifications with the daily summary.
- Payments or paid plans. The app is **free for everyone**; charging is only considered if it grows enough to need bigger infrastructure (section 9).

---

## 3. Tech Stack

| Area | Choice | Guide |
|---|---|---|
| Language | Java 21 | §3–§9, §26 |
| Framework | Spring Boot 3 (Web, Validation, Data JPA, Security, Actuator) | §12, §18, §19 |
| Database | PostgreSQL 16 + Flyway migrations | §16, §17 |
| External API calls | Spring `RestClient` + Jackson | §10, §11 |
| Scheduling | `@Scheduled` with a cron expression and time zone | – |
| Auth | Spring Security, BCrypt, JWT | §19 |
| Docs | springdoc-openapi (Swagger UI) | §18.7 |
| Tests | JUnit 5, Mockito, AssertJ, MockMvc, Testcontainers, WireMock | §4, §20 |
| Build | Gradle | §4.2 |
| Runtime | Docker + Docker Compose | §22 |
| CI | GitHub Actions | §27.3 |

---

## 4. Data Source: Decide This First ⚠️

Everything depends on where the stats come from. Candidates to evaluate:

| Source | Notes to verify |
|---|---|
| **balldontlie.io** | Documented REST API. Check which endpoints (box scores, advanced stats) are in the free tier, and the rate limits. |
| **API-Sports (API-Basketball / API-NBA)** | Documented, free tier with a daily request limit. Check that it includes per-player box scores. |
| **stats.nba.com** | The most detailed data, but **unofficial and undocumented**, often blocks automated requests, and its terms restrict use. Avoid it, especially if the app becomes public or paid. |
| Others (SportsDataIO, Sportradar…) | Professional and reliable, but paid. Relevant only if the app grows and you start charging. |

**Checklist for the chosen source:**
- [ ] Has per-player box scores for each game (MIN, PTS, REB, OREB, DREB, AST, STL, BLK, TOV, PF, FGM/FGA, 3PM/3PA, FTM/FTA, +/-).
- [ ] Has a way to get "games on date X".
- [ ] The free tier's request limit covers one daily import (about 15 games and 300–400 player lines).
- [ ] **Terms of use:** is a public (free) app allowed? Is commercial use allowed? If not, charging later means switching to a paid source, so keep the source behind an interface (section 6).
- [ ] Save a few real JSON responses as test fixtures.

---

## 5. Effectiveness Metrics

All metrics are calculated from the stored raw box scores in one pure Java class, `PlayerMetrics` (easy to unit test with TDD, §20.4).

| Metric | Formula | Meaning |
|---|---|---|
| **TS%** (true shooting) | `PTS / (2 × (FGA + 0.44 × FTA))` | Scoring efficiency including 3s and free throws |
| **eFG%** (effective FG%) | `(FGM + 0.5 × 3PM) / FGA` | Field goal % with a bonus for 3-pointers |
| **Game Score** (Hollinger) | `PTS + 0.4·FGM − 0.7·FGA − 0.4·(FTA − FTM) + 0.7·OREB + 0.3·DREB + STL + 0.7·AST + 0.7·BLK − 0.4·PF − TOV` | One number for a single game's overall performance |
| **Per 36 minutes** | `stat × 36 / MIN` | Fair comparison between starters and bench players |
| **AST/TOV ratio** | `AST / TOV` | Ball security |
| **Trend** | average of the last 5 or 10 games minus the season average | Is the player getting better or worse right now? |

Edge cases to handle and test: 0 minutes played (DNP), 0 shot attempts (avoid division by zero), 0 turnovers.

---

## 6. Architecture

One Spring Boot application (a "modular monolith"), split into packages by feature (§18.1):

```
com.example.nbatracker
├── ingestion/        ← daily import job, NbaDataClient interface + implementation, SyncRun log
├── team/             ← teams, team schedule and results
├── player/           ← players, game logs, metrics, comparisons
├── stats/            ← PlayerMetrics (pure calculations)
├── user/             ← registration, login, JWT
├── follow/           ← followed teams and players
├── digest/           ← personal daily summary
└── common/           ← error handling, configuration, security config
```

```
            08:00 Europe/Warsaw
                   │
          ┌────────▼─────────┐   HTTP    ┌────────────────────┐
          │ DailySyncJob     ├──────────►│ External NBA API   │
          │ (@Scheduled)     │◄──────────┤ (via NbaDataClient)│
          └────────┬─────────┘   JSON    └────────────────────┘
                   │ upsert
          ┌────────▼─────────┐
          │   PostgreSQL     │◄──── Flyway migrations
          └────────┬─────────┘
                   │ JPA / SQL aggregations
          ┌────────▼─────────┐
 user ───►│ REST API         │ (Spring Security + JWT, Swagger UI)
          └──────────────────┘
```

**Key design decision:** the rest of the app depends on an `NbaDataClient` **interface**, not on a specific provider (Dependency Inversion, §23.2). Switching data sources means writing one new class. It also makes testing easy.

---

## 7. Data Model (first version)

```
users            (id, email UNIQUE, password_hash, role [USER|ADMIN], created_at)
teams            (id, external_id UNIQUE, name, abbreviation, conference, division)
players          (id, external_id UNIQUE, first_name, last_name, position, team_id → teams)
games            (id, external_id UNIQUE, game_date, season, status,
                  home_team_id → teams, away_team_id → teams, home_score, away_score)
player_game_stats(id, player_id → players, game_id → games, team_id → teams,
                  minutes, pts, oreb, dreb, reb, ast, stl, blk, tov, pf,
                  fgm, fga, fg3m, fg3a, ftm, fta, plus_minus,
                  UNIQUE (player_id, game_id))
followed_teams   (user_id → users, team_id → teams,     PRIMARY KEY (user_id, team_id))
followed_players (user_id → users, player_id → players, PRIMARY KEY (user_id, player_id))
sync_runs        (id, started_at, finished_at, status [RUNNING|SUCCESS|FAILED],
                  for_date, games_imported, error_message)
```
- `external_id` is the provider's ID. Imports **upsert** by it, so re-running a sync never creates duplicates (the job is **idempotent**, §11.5).
- Indexes: `player_game_stats(player_id)`, `games(game_date)`, `players(last_name)`.
- Store **raw** stats and calculate metrics when reading. Store precomputed values only if it gets slow.

---

## 8. REST API (first version)

| Method & path | Description | Auth |
|---|---|---|
| `POST /api/auth/register` | create an account | public |
| `POST /api/auth/login` | returns a JWT | public |
| `GET /api/teams` | all teams | public |
| `GET /api/teams/{id}/games?from=&to=` | team results | public |
| `GET /api/players?search=&page=&size=` | search players (paginated) | public |
| `GET /api/players/{id}` | player profile + season averages + metrics | public |
| `GET /api/players/{id}/games?last=10` | game log with per-game metrics | public |
| `GET /api/players/{id}/trend?last=10` | last N vs season average | user |
| `GET /api/players/compare?ids=1,2,3` | side-by-side comparison | user |
| `DELETE /api/me` | delete my account and all my data | user |
| `GET /api/me/follows` | my followed teams and players | user |
| `PUT /api/me/follows/players/{id}` / `DELETE …` | follow / unfollow a player | user |
| `PUT /api/me/follows/teams/{id}` / `DELETE …` | follow / unfollow a team | user |
| `GET /api/me/digest?date=` | **my daily summary** (default: last night) | user |
| `POST /api/admin/sync?date=` | manually re-run the import for a date | admin |
| `GET /api/admin/sync-runs` | import history and errors | admin |

`PUT` for following makes it idempotent: following twice is harmless.

---

## 9. Free for Everyone (Monetization Only If It Grows)

**Now:** every user gets every feature for free. There are no paid plans, no `plan` column and no paywalls. Building paid tiers before anyone uses the app would be wasted work (YAGNI, §23.1).

**Protecting the system** (not a paywall, just fair use):
- Generous sanity limits so one account can't overload the app, e.g. follow at most 100 players and all 30 teams. Configure them in one place with `@ConfigurationProperties` (§18.5) and return a clear `400`/`409` with a `ProblemDetail` message when exceeded.
- Rate limiting per user/IP on the API (e.g. Bucket4j) if it's ever public.
- The daily import costs the same whether you have 1 user or 10,000, because it runs once for everyone. Only API traffic grows with users.

**If it grows and you need to scale (and start charging):**
- Signs it's time: hosting costs rise, or the data provider's free tier is no longer enough.
- Then add: a `plan` column on `users` (one Flyway migration), a paid data provider, caching (Redis), and payments (e.g. Stripe).
- Clean layers (§18.1) and the `NbaDataClient` interface keep this change small, so nothing needs to be designed for it up front.
- **Before charging money:** check the data provider's terms for commercial use (section 4).

**Already needed for a free public app (EU users, GDPR):** a short privacy policy, storing only what's needed (email + password hash), and a way for users to delete their account and data (`DELETE /api/me`).

---

## 10. The 08:00 Import: Details That Matter

```java
@Scheduled(cron = "0 0 8 * * *", zone = "Europe/Warsaw")
public void importLastNight() { ... }
```
- **Which date?** NBA dates are US dates. At 08:00 in Warsaw it's about 02:00 in New York, so "last night" in Warsaw is **yesterday's date in US Eastern time**. Calculate it with `ZoneId.of("America/New_York")`, and write a test for it.
- **Late games:** a West Coast game tipping off at 22:30 Eastern ends around 07:00–07:30 in Warsaw, so at 08:00 some stats may not be final yet. Plan for it: only import games with status *Final*, and re-run at, say, 10:00 and 14:00 for any game that wasn't final. Re-syncing the previous day also picks up official stat corrections.
- **Failures:** log each run in `sync_runs`, retry with a delay if the provider is down or rate-limits you (HTTP 429), and never leave half-imported data (one transaction per game, §17.5).
- **Running more than one app instance later:** use ShedLock so the job runs only once.

---

## 11. Testing Plan

| What | How |
|---|---|
| `PlayerMetrics` formulas | Plain JUnit, written test-first, including edge cases (0 minutes, 0 attempts) |
| Date logic for "last night" | Unit tests with a fixed `Clock` (inject `Clock` as a bean, §12.3) |
| Mapping provider JSON → entities | Unit tests using the saved real JSON fixtures |
| `NbaDataClient` HTTP behavior | WireMock: success, 404, 429 rate limit, 500, timeout |
| Import is idempotent | Testcontainers + PostgreSQL: run the import twice, assert no duplicates |
| Follow limits (fair-use) | Service tests with Mockito |
| Controllers, validation, security | `@WebMvcTest` + MockMvc (401 / 403 / 400 cases) |

---

## 12. Milestones

Learn the guide topics as each milestone needs them. Times assume about 6 hours a week.

### M0 – Data source spike (1–2 weeks) · §10, §11
- [ ] Compare the sources in section 4 and read their terms.
- [ ] Small Java program: fetch yesterday's games and box scores, print them.
- [ ] Save sample JSON responses for tests.
- [ ] Decide on a source and write down why in the README.

### M1 – Project skeleton (1 week) · §12, §14, §16, §22, §27.3
- [ ] Spring Boot project (start.spring.io), Git repository on GitHub.
- [ ] `docker-compose.yml` with PostgreSQL, Flyway `V1__init.sql` with the tables from section 7.
- [ ] GitHub Actions running `./gradlew build`.
- [ ] `/actuator/health` returns UP.

### M2 – Daily import (2–3 weeks) · §8, §17, §20, §25
- [ ] `NbaDataClient` interface + implementation using `RestClient`.
- [ ] Map JSON → entities, upsert by `external_id`.
- [ ] `sync_runs` log + `POST /api/admin/sync?date=` for manual runs.
- [ ] `@Scheduled` job at 08:00 Warsaw + retry run for unfinished games.
- [ ] Tests: WireMock for the client, Testcontainers for idempotency.
- [ ] Backfill: import the current season so far.

### M3 – Stats and metrics (2 weeks) · §7, §17.3, §17.4, §24
- [ ] `PlayerMetrics` built with TDD.
- [ ] Player and team endpoints, search with paging.
- [ ] Season averages and last-N trends with SQL aggregations.
- [ ] Check for N+1 queries with `show-sql`.

### M4 – Users and follows (2 weeks) · §18, §19
- [ ] Register and login with BCrypt + JWT.
- [ ] Follow/unfollow teams and players.
- [ ] Fair-use follow limits.
- [ ] `DELETE /api/me` to delete an account and its data.
- [ ] Security tests (401/403).

### M5 – Personal daily summary (1–2 weeks)
- [ ] `GET /api/me/digest`: last night's results of followed teams, followed players' lines with Game Score and trend arrows (↑ ↓).
- [ ] Highlight standout performances (e.g. Game Score well above the player's average).

### M6 – Polish and publish (1–2 weeks) · §18, §22, §27.4
- [ ] Consistent errors (`ProblemDetail`), validation everywhere.
- [ ] Swagger UI with descriptions and examples.
- [ ] Dockerfile; the whole stack starts with `docker compose up`.
- [ ] README: the story, screenshots, how to run it, architecture, decisions, next steps.
- [ ] Optional: deploy it online so recruiters can try it.

**Total: roughly 3–4 months** after you're comfortable with the basics (guide sections 3–9). You can start M0 earlier, because it's good practice for HTTP and JSON.

### Later ideas
- React frontend with charts of player trends.
- Email summary every morning.
- Alerts ("player X scored 40+", "player Y's TS% is dropping").
- Redis caching for popular players.
- Only if the app grows: paid plans to cover hosting and a paid data provider.

---

## 13. Risks

| Risk | Mitigation |
|---|---|
| Data provider changes, limits or shuts down its free tier | `NbaDataClient` interface; saved fixtures keep tests working |
| Terms forbid public or commercial use | Check in M0; switch to a paid provider only if you start charging |
| Late games / stat corrections | Import only *Final* games, re-sync later in the day |
| Scope creep | Finish the MVP before the frontend and anything paid |
| Time zones and DST bugs | Use `ZonedDateTime` + an injected `Clock`, with tests around DST change dates |

---

## 14. Interview Talking Points This Project Gives You
- Why you built it (the story) and what it saves you.
- Designing an idempotent daily import and handling a flaky external API.
- Time zones: the Warsaw schedule vs US game dates.
- Hiding the data provider behind an interface, and why.
- Effectiveness metrics, tested with TDD.
- Keeping it free and simple now (YAGNI), with clean layers so scaling and paid plans can be added later.
- How you tested it: unit, WireMock, Testcontainers, MockMvc.

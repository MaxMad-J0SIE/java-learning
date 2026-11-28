# Car News Tracker – Project Plan

> Working name: **car-news-tracker** (pick a better one later).
> Portfolio project built on the topics in `JavaNote.md`. Section references (§) point to that guide.

---

## 1. The Story (for your README and interviews)

> "I'm into cars and follow a few brands and topics closely. The news was spread over a lot of websites, so every day I opened many tabs and still missed things, or read the same story five times. So I built a backend that collects car news from many sources' RSS feeds, tags every article with the brands and models it mentions, groups duplicate stories, and gives each user a personal feed and a morning summary of only what they follow."

Recruiters remember projects with a real reason behind them. Make the story yours: name the brands you follow and how much time it saves you once you're using it.

---

## 2. Scope

### MVP (version 1)
- Every **30 minutes**, fetch the RSS/Atom feeds of a list of car news sites (start with 10–20 sources).
- Store each article's **title, short summary, link, source and publication date**, without duplicates.
- Automatically **tag articles** with brands, models and categories (EV, motorsport, recall, new model, review…).
- **Group duplicate stories:** the same news from several sites is shown once, with all the sources listed.
- **Users:** register, log in, follow brands, models and categories.
- **Personal feed:** paginated news about what you follow.
- **Search** across all articles (PostgreSQL full-text search).
- **Bookmarks** ("read later").
- REST API documented with Swagger UI, running with `docker compose up`.

### Not in the MVP (later)
- Email digest every morning at 08:00 (Warsaw).
- Official vehicle recalls from the NHTSA API as an extra source.
- "Trending" brands and topics of the week.
- Frontend (React), added after the API is solid.
- Payments or paid plans. The app is **free for everyone**.

---

## 3. Tech Stack

| Area | Choice | Guide |
|---|---|---|
| Language | Java 21 (virtual threads, records, sealed types) | §3–§9, §25, §26 |
| Framework | Spring Boot 3 (Web, Validation, Data JPA, Security, Actuator) | §12, §18, §19 |
| Database | PostgreSQL 16 + Flyway migrations, full-text search, `pg_trgm` | §16, §17 |
| RSS/Atom parsing | **Rome** (`com.rometools:rome`) | §10 |
| HTML cleanup | **jsoup** (strip HTML from summaries) | – |
| HTTP | Spring `RestClient` / `java.net.http.HttpClient`, conditional requests | §11 |
| Scheduling | `@Scheduled` (fixed delay for feeds, cron + time zone for the digest) | – |
| Auth | Spring Security, BCrypt, JWT | §19 |
| Email (later) | Spring Mail + Thymeleaf templates, **Mailpit** for local testing | – |
| Docs | springdoc-openapi (Swagger UI) | §18.7 |
| Tests | JUnit 5, Mockito, AssertJ, MockMvc, Testcontainers, WireMock | §4, §20 |
| Build | Gradle | §4.2 |
| Runtime | Docker + Docker Compose | §22 |
| CI | GitHub Actions | §27.3 |

---

## 4. Sources and Terms of Use: Decide This First ⚠️

The project stays legal and fair by following these rules. Write them in the README.

**Which sources:**
- Only sites that **publish an RSS or Atom feed**. A feed exists so that apps can read it, unlike scraping HTML pages.
- Look for feeds on big international car news sites, Polish car news portals, manufacturers' press/media pages and motorsport sites. Usually there's an RSS icon, a `/feed` or `/rss` URL, or a `<link rel="alternate" type="application/rss+xml">` tag in the page's HTML.
- Later: **NHTSA recalls API**, a free official API (verify the endpoints and limits when you add it).

**What you store and show:**
- ✅ Title, a **short** summary (cut to about 300 characters), the link, the source name and the publication date.
- ❌ Never the full article text, and no copied images. The app always **sends the reader to the original article**.
- If a site asks to be removed, disable it (`sources.enabled = false`).

**Being polite to the sites:**
- Fetch each feed at most every 30 minutes.
- Use conditional requests (`ETag` / `If-Modified-Since`, section 10), so an unchanged feed costs almost nothing.
- Send a clear `User-Agent`, e.g. `car-news-tracker/1.0 (+https://github.com/<you>/car-news-tracker)`.

**Checklist for every source you add:**
- [ ] It has a working RSS or Atom feed.
- [ ] Its terms of use don't forbid reading the feed in an app.
- [ ] Save a copy of the feed as a test fixture (`src/test/resources/feeds/`).

---

## 5. Tagging and Duplicate Detection

This is the "smart" part of the project. Keep it in pure Java classes so it's easy to unit test with TDD (§20.4).

### Brand and model tagging (`ArticleTagger`)
- A **dictionary** in the database: `brands` + `brand_aliases` (e.g. Volkswagen ← "VW", "Volkswagen", "Volkswagena"; Mercedes-Benz ← "Mercedes", "Merc", "AMG") and `models` per brand.
- Search the **title + summary** for the aliases, case-insensitive, matching **whole words only** (`\b...\b`), so "Seat" doesn't match "seating".
- Find models only for brands that matched, so "Golf" alone isn't tagged unless the article is also about Volkswagen, which avoids false matches. Decide this rule and test it.
- Polish word endings ("Toyoty", "BMW-a", "Skodą"): start with aliases for the most common forms, and write tests with real Polish titles.

### Categories (`CategoryClassifier`)
Simple keyword rules to start, e.g.:

| Category | Example keywords |
|---|---|
| EV | electric, EV, battery, charging, elektryczny, ładowanie |
| Motorsport | F1, WRC, Le Mans, rally, race, wyścig |
| Recall | recall, akcja serwisowa, wezwanie |
| New model | revealed, unveiled, debut, premiera |
| Review | review, test, first drive |

### Duplicate stories (`StoryMatcher`)
1. **Same article twice:** normalize the URL (lower-case host, remove `utm_*` parameters and the `#fragment`) and keep a `UNIQUE` constraint on it.
2. **Same story on different sites:** if two articles from the last **48 hours** have very similar titles and share at least one brand, put them in the same `story`.
   - Title similarity: start with **Jaccard similarity** of word sets in Java, or use PostgreSQL `pg_trgm` `similarity()`.
   - The threshold (e.g. 0.6) goes in `@ConfigurationProperties` (§18.5), so you can tune it.

Edge cases to test: empty summary, title with HTML entities (`&amp;`), a brand alias inside another word, two different news items about the same brand on the same day (must **not** be merged).

---

## 6. Architecture

One Spring Boot application (a "modular monolith"), split into packages by feature (§18.1):

```
com.example.carnews
├── source/           ← news sources, admin management
├── ingestion/        ← FeedFetchJob, FeedClient, FeedParser, fetch_runs log
├── article/          ← articles, stories, search, ArticleTagger, CategoryClassifier, StoryMatcher
├── catalog/          ← brands, brand aliases, models, categories
├── user/             ← registration, login, JWT
├── follow/           ← followed brands, models, categories
├── feed/             ← personal feed, bookmarks
├── digest/           ← (later) morning email summary
└── common/           ← error handling, configuration, security config
```

```
           every 30 minutes
                   │
          ┌────────▼─────────┐  conditional GET  ┌──────────────────┐
          │ FeedFetchJob     ├──────────────────►│ RSS / Atom feeds │
          │ (@Scheduled,     │◄──────────────────┤ (many sites)     │
          │ virtual threads) │  200 XML / 304    └──────────────────┘
          └────────┬─────────┘
                   │ parse (Rome) → clean (jsoup) → tag → match story
          ┌────────▼─────────┐
          │   PostgreSQL     │◄──── Flyway migrations
          │  + full-text     │
          └────────┬─────────┘
                   │ JPA / SQL
          ┌────────▼─────────┐
 user ───►│ REST API         │ (Spring Security + JWT, Swagger UI)
          └──────────────────┘
```

**Key design decisions:**
- The import depends on a `NewsSource` **interface** (`fetch()` → list of articles), not on RSS directly (Dependency Inversion, §23.2). RSS is one implementation, and the NHTSA recalls API becomes another one later. Tests use a fake.
- The fetch-and-parse part and the tagging part are separate classes, so you can test the tagging without any HTTP.

---

## 7. Data Model (first version)

```
users              (id, email UNIQUE, password_hash, role [USER|ADMIN], created_at)

sources            (id, name, site_url, feed_url UNIQUE, language [PL|EN],
                    enabled, etag, last_modified, last_fetched_at,
                    consecutive_failures, last_error)
fetch_runs         (id, source_id → sources, started_at, finished_at,
                    status [SUCCESS|NOT_MODIFIED|FAILED], http_status,
                    new_articles, error_message)

stories            (id, title, first_seen_at)
articles           (id, source_id → sources, story_id → stories,
                    guid, url UNIQUE, title, summary, published_at, fetched_at,
                    search_vector TSVECTOR,
                    UNIQUE (source_id, guid))

brands             (id, name UNIQUE, slug UNIQUE)
brand_aliases      (id, brand_id → brands, alias UNIQUE)
models             (id, brand_id → brands, name, slug, UNIQUE (brand_id, slug))
categories         (id, name UNIQUE, slug UNIQUE)
article_brands     (article_id → articles, brand_id → brands,         PRIMARY KEY (article_id, brand_id))
article_models     (article_id → articles, model_id → models,         PRIMARY KEY (article_id, model_id))
article_categories (article_id → articles, category_id → categories,  PRIMARY KEY (article_id, category_id))

followed_brands     (user_id → users, brand_id → brands,         PRIMARY KEY (user_id, brand_id))
followed_models     (user_id → users, model_id → models,         PRIMARY KEY (user_id, model_id))
followed_categories (user_id → users, category_id → categories,  PRIMARY KEY (user_id, category_id))
bookmarks           (user_id → users, article_id → articles, created_at, PRIMARY KEY (user_id, article_id))
```
- Saving articles is **idempotent**: the same item (same `guid` from the same source, or the same normalized `url`) is never saved twice, so re-running a fetch is always safe (§11.5).
- `search_vector` is a generated column built from the title (weight A) and the summary (weight B), with a **GIN index**.
- Other indexes: `articles(published_at DESC)`, `articles(story_id)`, `article_brands(brand_id)`.
- Seed the brands, aliases, models and categories with a Flyway migration (`V2__seed_catalog.sql`).

---

## 8. REST API (first version)

| Method & path | Description | Auth |
|---|---|---|
| `POST /api/auth/register` | create an account | public |
| `POST /api/auth/login` | returns a JWT | public |
| `GET /api/articles?brand=&model=&category=&source=&page=&size=` | latest articles, filtered and paginated | public |
| `GET /api/articles/search?q=golf gti&page=` | full-text search | public |
| `GET /api/stories/{id}` | one story with all its articles from different sources | public |
| `GET /api/brands` / `GET /api/brands/{slug}/models` | the catalog | public |
| `GET /api/categories` | all categories | public |
| `GET /api/sources` | the list of sources (transparency) | public |
| `GET /api/me/feed?page=&size=` | **my personal feed** (stories about what I follow) | user |
| `GET /api/me/follows` | what I follow | user |
| `PUT /api/me/follows/brands/{slug}` / `DELETE …` | follow / unfollow a brand | user |
| `PUT /api/me/follows/models/{id}` / `DELETE …` | follow / unfollow a model | user |
| `PUT /api/me/follows/categories/{slug}` / `DELETE …` | follow / unfollow a category | user |
| `GET /api/me/bookmarks` | my bookmarks | user |
| `PUT /api/me/bookmarks/{articleId}` / `DELETE …` | add / remove a bookmark | user |
| `DELETE /api/me` | delete my account and all my data | user |
| `POST /api/admin/sources` / `PATCH /api/admin/sources/{id}` | add a source, enable or disable it | admin |
| `POST /api/admin/sources/{id}/fetch` | fetch one source right now | admin |
| `GET /api/admin/fetch-runs?sourceId=&status=` | fetch history and errors | admin |
| `POST /api/admin/articles/{id}/retag` | re-run tagging (after the dictionary changes) | admin |

`PUT` for following and bookmarks makes them idempotent: doing it twice is harmless.

---

## 9. Free for Everyone

**Now:** every feature is free. No paid plans, no `plan` column, no paywalls (YAGNI, §23.1).

**Fair use:**
- Sensible limits, e.g. follow at most 50 brands, 100 models and every category, and 500 bookmarks. Configure them with `@ConfigurationProperties` (§18.5) and return a clear `409` with a `ProblemDetail` message when they're exceeded.
- Rate limiting per user/IP (e.g. Bucket4j) if the app is ever public.
- Fetching costs the same for 1 user or 10 000, because each feed is fetched once for everyone.

**Needed for a public app (EU users, GDPR):** a short privacy policy, storing only what's needed (email + password hash), and a way for users to delete their account and data (`DELETE /api/me`).

**Never charge for the news content itself.** It belongs to the sources. If the app ever grows, any paid features should be your own work (e.g. advanced alerts), and you'd need to check every source's terms for commercial use first.

---

## 10. Fetching Feeds: Details That Matter

```java
@Scheduled(fixedDelayString = "${news.fetch.delay:PT30M}")
public void fetchAllSources() { ... }
```
- **`fixedDelay`, not `fixedRate`:** the next run starts 30 minutes after the previous one **finishes**, so runs never overlap.
- **In parallel:** fetch all enabled sources at the same time with `Executors.newVirtualThreadPerTaskExecutor()` (§25.4). Each source gets its own timeout (e.g. 10 s), so one slow site can't hold up the rest.
- **Conditional requests:** save each feed's `ETag` and `Last-Modified` response headers, and send them back as `If-None-Match` / `If-Modified-Since`. A `304 Not Modified` means there's nothing new: log `NOT_MODIFIED` and move on. Write a test for it.
- **One broken source must not break the others:** catch errors per source, log them in `fetch_runs` and increase `consecutive_failures`. After e.g. 10 failures in a row, disable the source automatically and show it in the admin endpoint.
- **Messy data:** feeds have missing dates, dates in different formats, HTML inside titles, relative links and odd encodings. Have a fallback for each (e.g. no `published_at` → use `fetched_at`), and a test fixture for each problem you find.
- **Each article in its own transaction** (§17.5), so one bad item doesn't roll back the rest of the feed.
- **Time zones:** store all dates as `Instant` (UTC). Convert to Europe/Warsaw only when you display them, and in the digest.
- **Morning digest (later):** `@Scheduled(cron = "0 0 8 * * *", zone = "Europe/Warsaw")`, the news from the last 24 hours about what each user follows.
- **Running more than one app instance later:** use ShedLock so each job runs only once.

---

## 11. Testing Plan

| What | How |
|---|---|
| `ArticleTagger`, `CategoryClassifier`, `StoryMatcher` | Plain JUnit, written test-first, with real English and Polish titles (`@ParameterizedTest`) |
| URL normalization | Unit tests (`utm_*`, fragments, upper-case hosts) |
| Feed parsing | Unit tests with saved real RSS and Atom fixtures, plus broken ones (missing dates, HTML in titles) |
| HTTP behavior | WireMock: `200`, `304 Not Modified`, `404`, `500`, a timeout, a redirect |
| One failing source doesn't stop the others | Service test with WireMock: 3 sources, 1 of them returns `500` |
| Saving is idempotent | Testcontainers + PostgreSQL: fetch the same feed twice, assert no duplicates |
| Full-text search | Testcontainers + PostgreSQL (H2 doesn't support `tsvector`) |
| Personal feed | Testcontainers: a user follows BMW, sees BMW stories and no others |
| Follow limits | Service tests with Mockito |
| Controllers, validation, security | `@WebMvcTest` + MockMvc (401 / 403 / 400 cases) |
| Time logic | Inject `Clock` as a bean (§12.3), and use a fixed clock in tests |

---

## 12. Milestones

Learn the guide topics as each milestone needs them. Times assume about 6 hours a week.

### M0 – Feed spike (1 week) · §10, §11
- [ ] Find 10–20 car news RSS/Atom feeds (English and Polish) and check their terms.
- [ ] Small Java program: fetch one feed with `HttpClient`, parse it with Rome, print the titles and dates.
- [ ] Try a conditional request and see a `304` for yourself.
- [ ] Save a few feeds as test fixtures.

### M1 – Project skeleton (1 week) · §12, §14, §16, §22, §27.3
- [ ] Spring Boot project (start.spring.io), Git repository on GitHub.
- [ ] `docker-compose.yml` with PostgreSQL, Flyway `V1__init.sql` with the tables from section 7.
- [ ] GitHub Actions running `./gradlew build`.
- [ ] `/actuator/health` returns UP.

### M2 – Fetching and storing (2–3 weeks) · §8, §17, §20, §25
- [ ] `NewsSource` interface + RSS implementation (Rome + jsoup).
- [ ] Idempotent saving (unique `guid` / normalized `url`).
- [ ] `@Scheduled` job, sources fetched in parallel with virtual threads.
- [ ] `ETag` / `Last-Modified`, `fetch_runs` log, auto-disabling broken sources.
- [ ] Admin endpoints: add a source, fetch now, fetch history.
- [ ] Tests: WireMock for HTTP, Testcontainers for idempotency.

### M3 – Tagging and stories (2–3 weeks) · §6, §7, §20.4, §24
- [ ] `V2__seed_catalog.sql`: brands, aliases, models, categories.
- [ ] `ArticleTagger` and `CategoryClassifier` built with TDD.
- [ ] `StoryMatcher` built with TDD, then tune the threshold on real data.
- [ ] Re-tag endpoint for when the dictionary changes.

### M4 – Reading the news (2 weeks) · §16.6, §17.3, §17.4, §18
- [ ] Article list with filters and pagination, story endpoint.
- [ ] Full-text search with `tsvector` + a GIN index; test it with Testcontainers.
- [ ] Check for N+1 queries with `show-sql` (articles → brands → source is a classic case).

### M5 – Users, follows and the personal feed (2 weeks) · §18, §19
- [ ] Register and login with BCrypt + JWT.
- [ ] Follow/unfollow brands, models, categories; bookmarks.
- [ ] `GET /api/me/feed`: stories about anything the user follows, newest first, each story only once.
- [ ] Fair-use limits, `DELETE /api/me`, security tests (401/403).

### M6 – Polish and publish (1–2 weeks) · §18, §22, §27.4
- [ ] Consistent errors (`ProblemDetail`), validation everywhere.
- [ ] Swagger UI with descriptions and examples.
- [ ] Dockerfile; the whole stack starts with `docker compose up`.
- [ ] README: the story, the source rules from section 4, how to run it, architecture, decisions, next steps.
- [ ] Optional: deploy it online so recruiters can try it.

**Total: roughly 3–4 months** after you're comfortable with the basics (guide sections 3–9). You can do M0 earlier, because it's good practice for HTTP and parsing.

### Later ideas
- Morning email digest at 08:00 Warsaw (Spring Mail + Thymeleaf, Mailpit locally).
- NHTSA recalls as a second `NewsSource` implementation.
- "Trending this week": brands with the most stories compared with their usual number.
- Alerts: "a new story about the BMW M3".
- React frontend.
- Redis caching for the public article list.

### Optional side project: NBA Player Tracker 🏀
[`NBA_PROJECT_PLAN.md`](NBA_PROJECT_PLAN.md) is a fun second project with the same building blocks: a scheduled import, an external data provider behind an interface, users who follow things, and a personal summary. Good moments to start it:
- **After M6:** a second project shows you can repeat the patterns yourself, not only follow one plan.
- **Alongside M3:** if you want a break from text tagging, the NBA effectiveness metrics are another good TDD exercise.

Don't let it delay the car news tracker's MVP. One finished project is worth more than two half-built ones.

---

## 13. Risks

| Risk | Mitigation |
|---|---|
| A site removes or changes its feed | Auto-disable after repeated failures, admin can see it and fix the URL |
| A site's terms don't allow it, or it asks to be removed | Check in M0, store only title + short summary + link, disable the source on request |
| Feeds with broken or unusual data | Fallbacks for missing fields, a test fixture for every problem found |
| Tagging mistakes (false matches, Polish word endings) | Whole-word matching, aliases, tests with real titles, a re-tag endpoint |
| Wrong duplicate grouping | Configurable threshold, 48-hour window, must share a brand; test both "merge" and "don't merge" cases |
| Database grows forever | Index by date; later delete or archive articles older than e.g. 1 year (except bookmarked ones) |
| Scope creep | Finish the MVP before the digest, recalls and the frontend |

---

## 14. Interview Talking Points This Project Gives You
- Why you built it (the story) and what it saves you.
- Reading many sources **responsibly**: RSS only, short summaries, links to the original, conditional requests.
- Fetching many sources in parallel with virtual threads, with timeouts, so one bad source can't break the rest.
- HTTP details most juniors don't know: `ETag`, `If-Modified-Since`, `304 Not Modified`.
- Idempotent imports with unique constraints.
- Tagging and duplicate detection: the rules, the edge cases and how you tested them with TDD.
- PostgreSQL full-text search vs `LIKE '%...%'`, and why you used Testcontainers instead of H2 for it.
- Hiding the source type behind a `NewsSource` interface, and adding recalls later without changing the rest.
- How you tested it: unit, WireMock, Testcontainers, MockMvc.

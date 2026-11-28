# Theory and Concepts for a Junior Java Developer

> The "non-coding" knowledge: what things are, why they exist and how they fit together.
> Companion to `JavaNote.md`. Each topic says **when** to study it (which JavaNote section needs it).
> In JavaNote.md, look for the **📘 Theory first** notes at the start of sections.
>
> ★ = asked in junior interviews very often. Each topic ends with **self-check** questions: if you can answer them out loud, you're ready.

---

## Study Map

| Before JavaNote section… | Read these theory topics |
|---|---|
| §1 Environment | [T1](#t1-how-a-program-runs), [T2](#t2-the-terminal-and-operating-system-basics) |
| §3 Java Basics | [T3](#t3-numbers-and-text-inside-a-computer), [T4](#t4-memory-stack-heap-and-garbage-collection) |
| §4 Exercises + Tests | [T5](#t5-version-control), [T6](#t6-build-tools-and-dependencies), [T7](#t7-testing-theory) |
| §5 OOP, §7 Functional Java | [T8](#t8-programming-paradigms) |
| §10 JSON | [T9](#t9-data-formats-and-serialization) |
| §11 HTTP and REST | [T10](#t10-how-the-internet-works), [T11](#t11-apis), [T12](#t12-state-on-the-web-cookies-sessions-tokens) |
| §12 Spring | [T13](#t13-frameworks-inversion-of-control-and-dependency-injection) |
| §13 MongoDB, §16 SQL | [T14](#t14-databases-sql-vs-nosql) |
| §17 JPA | [T15](#t15-orm-object-relational-mapping) |
| §18 Spring Boot in Practice | [T16](#t16-software-architecture), [T17](#t17-environments-and-configuration), [T18](#t18-observability-logs-metrics-traces) |
| §19 Spring Security | [T19](#t19-security-fundamentals) |
| §22 Docker | [T20](#t20-containers-and-virtualization) |
| §25 Concurrency | [T21](#t21-concurrency-theory) |
| §27 Working Like a Professional | [T22](#t22-cicd), [T23](#t23-how-software-teams-work) |
| §28 What's Next / NBA project | [T24](#t24-scalability-and-distributed-systems), [T25](#t25-cloud-basics), [T26](#t26-frontend-backend-and-fullstack) |
| §29 Interviews / before applying | [T27](#t27-soft-skills), then review every ★ |

---

## Part 1 – How Computers Run Your Code

## T1. How a Program Runs
**Study before:** JavaNote §1

- **Source code:** text you write (`Main.java`).
- **Compiler:** translates source code into something a machine can run. `javac` turns `.java` into **bytecode** (`.class`).
- **JVM:** runs bytecode on any OS ("write once, run anywhere"). It first **interprets** bytecode, then the **JIT (Just-In-Time) compiler** turns frequently used ("hot") code into fast native machine code.
- **Compiled vs interpreted vs hybrid:** C/C++/Go compile straight to machine code; Python/JavaScript are interpreted (with JITs in modern engines); Java and C# are hybrid (bytecode + JIT).
- ★ **Compile-time vs runtime errors:** a missing semicolon or wrong type is caught by the compiler; `NullPointerException` or division by zero only happens while running.
- **Static vs dynamic typing:** Java checks types at compile time (static); Python/JavaScript at runtime (dynamic). Java is also **strongly typed**: no silent conversion of `"5"` to `5`.
- **JDK / JRE / JVM** (JavaNote §1): tools / runtime / the machine itself.

**Self-check:** What does `javac` produce? Why can the same `.class` file run on macOS and Linux? What is the JIT?

---

## T2. The Terminal and Operating System Basics
**Study before:** JavaNote §1 (setting `JAVA_HOME`)

- **Shell / terminal:** a text interface to the OS. On your Mac the shell is **zsh**.
- **File system:** absolute paths (`/Users/max/Desktop`) vs relative (`./src`, `../`); `~` = your home folder.
- **Process:** a running program with its own memory and an ID (PID). `ps`, `kill`.
- **Environment variables:** named values every program can read (`JAVA_HOME`, `PATH`, later `SPRING_PROFILES_ACTIVE`, database passwords).
- **`PATH`:** the list of folders the shell searches when you type a command such as `java`.
- **stdin / stdout / stderr, pipes, exit codes:** programs read input, write output and errors, and can be chained: `cat log.txt | grep ERROR`. Exit code `0` = success.
- **Permissions:** read/write/execute (`chmod +x gradlew`).
- **Package managers:** install software (Homebrew on macOS, `apt` on Ubuntu).

**Self-check:** What is `PATH` for? What's the difference between an environment variable and a Java variable? What does exit code 1 mean?

---

## T3. Numbers and Text Inside a Computer
**Study before:** JavaNote §3 (primitive types)

- **Binary:** everything is bits (0/1). 8 bits = 1 byte. `int` = 32 bits.
- **Integer overflow:** integers have a fixed range; `Integer.MAX_VALUE + 1` wraps around to a negative number (two's complement).
- **Hexadecimal:** base 16 (`0xFF` = 255), common in colors, memory addresses, hashes.
- ★ **Floating point (IEEE 754):** `float`/`double` store approximations in binary, so `0.1 + 0.2 = 0.30000000000000004`. Never use them for money. Use `BigDecimal`.
- **Characters and encoding:**
  - **ASCII:** 128 characters (English only).
  - **Unicode:** a number ("code point") for every character in every language, including emoji.
  - **UTF-8:** the dominant way of storing Unicode as bytes (1–4 bytes per character). Use it everywhere.
  - Java's `char` is 16 bits (UTF-16), so some characters (many emoji) take **two** `char`s, and `"😀".length() == 2`. (See the *10 Unicode Myths* video in the note.)
  - Wrong encoding is why you sometimes see `Å‚` instead of `ł`.

**Self-check:** Why is `0.1 + 0.2 != 0.3`? What's the difference between Unicode and UTF-8? What happens when an `int` overflows?

---

## T4. Memory: Stack, Heap and Garbage Collection
**Study before:** JavaNote §3.3 (methods) and §5 (objects)

- ★ **Stack:** each method call gets a **frame** holding its local variables (primitives and *references*). It's freed automatically when the method returns. Very fast, small. Too-deep recursion gives `StackOverflowError`.
- ★ **Heap:** where all **objects** live (`new Car()`). Shared by all threads.
- **Reference:** a variable that points to an object on the heap. `null` = points to nothing.
- ★ **Pass-by-value:** Java copies the value into the method. For objects, the copied value is the reference, so the method can change the object but not the caller's variable.
- ★ **Garbage collection:** the JVM automatically frees objects that are no longer **reachable** from any live reference. Most objects die young, so the heap is split into generations (young/old). GC pauses can slow an application down.
- **Memory leaks still happen in Java:** e.g. objects kept forever in a `static` list. Running out of heap gives `OutOfMemoryError`.
- **Immutability:** objects that never change (`String`, records) are safe to share.

**Self-check:** Where does `int x = 5` inside a method live? Where does `new ArrayList<>()` live? When can an object be garbage-collected?

---

## Part 2 – Tools and Practices

## T5. Version Control
**Study before:** JavaNote §4. **Start using Git from your first exercises**; don't wait for §14.

- **Why:** a history of every change, the ability to go back, and safe collaboration with others.
- **Git** is the tool; **GitHub/GitLab** are websites that host Git repositories and add pull requests, issues and CI.
- **Repository:** the project + its full history.
- **Commit:** a snapshot of the project with a message and an author.
- **Working directory → staging area → repository:** edit files, `git add` the ones you want, `git commit`.
- ★ **Branch:** an independent line of work (technically a movable pointer to a commit).
- ★ **Merge vs rebase:** merge joins two branches with a merge commit (keeps the real history); rebase replays your commits on top of another branch (linear history). Never rebase commits others already use.
- **Remote:** a copy on a server (`origin`). `push` sends, `fetch` downloads, `pull` = fetch + merge.
- **Conflict:** two changes to the same lines; a human decides the result.
- ★ **Pull request (PR):** a request to merge a branch, where code review happens.
- **.gitignore:** files Git should never track (build output, IDE files, secrets).

**Self-check:** What's the difference between Git and GitHub? Merge vs rebase? What is a pull request for?

---

## T6. Build Tools and Dependencies
**Study before:** JavaNote §4.2 (Gradle), §21 (Maven)

- **Build tool:** automates compiling, testing, packaging and dependency downloads (Gradle, Maven).
- **Dependency:** a library your code uses (JUnit, Jackson, Spring).
- **Coordinates:** `group:artifact:version`, e.g. `org.junit.jupiter:junit-jupiter:5.10.0`.
- **Repository:** where libraries are downloaded from (**Maven Central**).
- **Transitive dependencies:** your dependencies' dependencies are downloaded too; version conflicts can happen.
- **Scopes/configurations:** needed for compiling, only at runtime, or only for tests (`testImplementation`).
- **Artifact:** the build output, usually a **JAR**. Spring Boot builds a "fat JAR" with all dependencies inside, runnable with `java -jar`.
- **Wrapper** (`gradlew`, `mvnw`): pins the build tool version so everyone builds the same way.
- **Semantic versioning:** `MAJOR.MINOR.PATCH` (see [T22](#t22-cicd)).

**Self-check:** What does a build tool do? What is a transitive dependency? What's inside a Spring Boot JAR?

---

## T7. Testing Theory
**Study before:** JavaNote §4.2, revisit before §15 and §20

- ★ **Why test:** catch bugs early, refactor safely, document behavior, prevent **regressions** (old bugs coming back).
- ★ **Types:**
  - **Unit:** one class/function in isolation; milliseconds.
  - **Integration:** several parts together (service + real database).
  - **End-to-end (E2E):** the whole system as a user would use it.
- ★ **Test pyramid:** many unit tests, fewer integration tests, very few E2E tests.
- **Test doubles:**
  - **Dummy:** passed around, never used.
  - **Stub:** returns prepared answers.
  - **Fake:** a working but simplified implementation (an in-memory repository).
  - **Mock:** records calls so you can verify them.
  - **Spy:** wraps a real object.
- **Good tests are FIRST:** Fast, Independent, Repeatable, Self-validating, Timely.
- **Structure:** Arrange–Act–Assert / Given–When–Then.
- **TDD:** red → green → refactor. **BDD:** tests written as behavior specifications (Spock's `given/when/then`).
- **Code coverage:** the % of code executed by tests. Useful, but 100% coverage doesn't mean good tests.
- **Flaky test:** sometimes passes, sometimes fails (time, randomness, order). Fix or delete it.

**Self-check:** Unit vs integration test? What's a mock? Why is the pyramid shaped like that?

---

## T8. Programming Paradigms
**Study before:** JavaNote §5 (OOP) and again before §7 (Functional Java)

- **Imperative / procedural:** step-by-step instructions that change state (loops, variables).
- ★ **Object-oriented:** model the program as objects with state and behavior. The four pillars:
  - **Encapsulation:** hide state behind methods.
  - **Inheritance:** reuse and extend a base class.
  - **Polymorphism:** one interface, many implementations.
  - **Abstraction:** expose *what*, hide *how*.
- ★ **Functional:**
  - **Pure functions:** same input → same output, no side effects.
  - **Immutability.**
  - **Functions as values** (lambdas), **higher-order functions** (functions that take or return functions).
- **Declarative vs imperative:** describe *what* you want (`stream().filter(...)`, SQL) vs *how* to do it (a `for` loop).
- Java is primarily OOP with functional features since Java 8. Good modern Java mixes both.

**Self-check:** Name and explain the four OOP pillars. What is a pure function? Is SQL declarative or imperative?

---

## Part 3 – The Web

## T9. Data Formats and Serialization
**Study before:** JavaNote §10

- **Serialization:** turning an object into bytes/text to store or send. **Deserialization:** the reverse.
- **JSON:** the web standard. Types: object `{}`, array `[]`, string, number, boolean, `null`. No comments, no dates (dates are sent as ISO-8601 strings, e.g. `"2026-11-10T08:00:00Z"`).
- **XML:** older, verbose, still used in enterprise/banking and in Maven's `pom.xml`.
- **YAML:** human-friendly, indentation matters; used for configuration (`application.yml`, Docker Compose, GitHub Actions).
- **CSV:** simple tables.
- **Binary formats** (Protocol Buffers, Avro): smaller and faster, used between services (gRPC, Kafka).
- **Schema:** a formal description of the expected structure (JSON Schema, OpenAPI).

**Self-check:** What is serialization? Why is JSON so popular? How should dates be sent in JSON?

---

## T10. How the Internet Works
**Study before:** JavaNote §11

- **IP address:** the address of a machine (`142.250.74.78`). **IPv4** vs **IPv6**. **Private** IPs (`192.168.x.x`) are only inside your network.
- **localhost / 127.0.0.1:** your own machine.
- ★ **Port:** a number identifying a service on a machine: 80 HTTP, 443 HTTPS, 5432 PostgreSQL, 27017 MongoDB, 8080 your Spring app.
- ★ **DNS:** the internet's phone book; turns `nba.com` into an IP address.
- **TCP vs UDP:** TCP is connection-based, reliable and ordered (HTTP, databases). UDP is fast but has no delivery guarantee (video calls, games, DNS).
- ★ **HTTPS / TLS:** encryption + a **certificate** proving the server is who it claims to be.
- ★ **What happens when you type a URL and press Enter:**
  1. The browser parses the URL (protocol, domain, path).
  2. DNS lookup: domain → IP (checking caches first).
  3. TCP connection to the server's IP on port 443.
  4. TLS handshake: certificate check, encryption keys agreed.
  5. An HTTP request is sent (`GET /path`, headers, cookies).
  6. The server (maybe behind a load balancer) processes it, possibly querying a database.
  7. The HTTP response comes back (status code, headers, body).
  8. The browser renders HTML/CSS, runs JavaScript, and fetches images, scripts and API data with more requests.
- **Latency vs bandwidth:** how long one round trip takes vs how much data per second.

**Self-check:** Walk through what happens when you open a website. What is DNS? What does a port identify?

---

## T11. APIs
**Study before:** JavaNote §11. **This is "what is an API" before you write one.**

- ★ **API (Application Programming Interface):** a defined way for one piece of software to use another, i.e. a **contract**: which requests you can make, in what format, and what you get back. The `List` interface is an API; so is the NBA data service your project will call.
- ★ **Web API:** an API accessed over HTTP.
- ★ **REST:** an architectural style for web APIs:
  - **Resources** with URLs (`/players/42`).
  - Standard **HTTP methods** (GET, POST, PUT, PATCH, DELETE).
  - **Stateless:** each request carries everything needed.
  - **Representations** (usually JSON).
  - Cacheable responses, and a layered system (client doesn't know whether it talks to the real server or a proxy).
- **Other API styles:**
  - **GraphQL:** one endpoint; the client asks for exactly the fields it needs.
  - **gRPC:** fast binary calls, mostly between backend services.
  - **WebSockets / Server-Sent Events:** live push from the server (e.g. live scores).
  - **Webhooks:** "don't call us, we'll call you". The other system sends an HTTP request to *your* URL when something happens.
- **API design topics:**
  - **Versioning** (`/api/v1/...`).
  - **Pagination.**
  - **Rate limiting:** too many requests gives `429 Too Many Requests`.
  - **Authentication** (API keys, tokens).
  - **Error format.**
  - **Documentation (OpenAPI/Swagger).**
- **Public vs private (internal) APIs; SDK:** a library that wraps an API for a given language.
- ★ **Idempotency** and **safe methods** (JavaNote §11.2, §11.5).

**Self-check:** What is an API, in one sentence? What makes an API RESTful? REST vs GraphQL? What does HTTP 429 mean, and what should a client do?

---

## T12. State on the Web: Cookies, Sessions, Tokens
**Study before:** JavaNote §11, again before §19

- ★ **HTTP is stateless:** the server doesn't remember previous requests, so "who is logged in" needs a mechanism.
- **Cookie:** small data the server asks the browser to store and send back with every request to that domain. Flags: `HttpOnly`, `Secure`, `SameSite` (JavaNote §29.1).
- **Server-side session:** the server stores session data, and the cookie holds only a random session ID.
- **Token-based (JWT):** the server signs a token containing user info; the client sends it in the `Authorization: Bearer ...` header. The server stores nothing (stateless).
- **localStorage / sessionStorage:** browser storage readable by JavaScript (vulnerable to XSS).
- ★ **Same-origin policy and CORS:** the browser blocks a page from reading responses from another origin (protocol + domain + port) unless that server allows it with CORS headers.

**Self-check:** Why do we need cookies or tokens at all? Session vs JWT: pros and cons? What is CORS, and who enforces it?

---

## Part 4 – Frameworks and Data

## T13. Frameworks, Inversion of Control and Dependency Injection
**Study before:** JavaNote §12

- ★ **Library vs framework:** *you* call a library (Jackson); a framework calls *your* code (Spring calls your controller when a request arrives). That reversal is **Inversion of Control (IoC)**.
- ★ **Dependency Injection:** a form of IoC: objects receive their dependencies instead of creating them. Makes code loosely coupled and testable.
- **IoC container / ApplicationContext:** creates beans, wires them together, manages their lifecycle.
- ★ **Proxy / AOP (Aspect-Oriented Programming):** Spring wraps your beans in proxy objects to add behavior "around" methods (transactions, security, caching, logging) without changing your code. This is how `@Transactional` works.
- **Convention over configuration / auto-configuration:** Spring Boot sets sensible defaults based on the libraries you add.
- **Annotations:** metadata on code (`@Service`) that frameworks read at runtime.

**Self-check:** Library vs framework? What is IoC? How does `@Transactional` add a transaction without you writing that code?

---

## T14. Databases: SQL vs NoSQL
**Study before:** JavaNote §13 (MongoDB) and §16 (SQL)

- **Why a database, not files:** concurrent access, querying, transactions, integrity, indexes, backups.
- ★ **Relational (SQL):** tables with a fixed schema, relations through keys, SQL, strong **ACID** guarantees (PostgreSQL, MySQL, Oracle).
- ★ **NoSQL families:**

  | Type | Example | Good for |
  |---|---|---|
  | Document | MongoDB | flexible, nested data |
  | Key–value | Redis | caching, sessions, counters |
  | Wide-column | Cassandra | massive write volumes |
  | Graph | Neo4j | relationships (social networks, recommendations) |

- **ACID vs BASE:** strict transactions vs "Basically Available, Soft state, Eventually consistent".
- **Replication:** copies of data on several servers (availability, read scaling). **Sharding:** splitting data across servers (write scaling).
- **CAP theorem** (see [T24](#t24-scalability-and-distributed-systems)).
- ★ **How to choose:** default to a relational database. Pick NoSQL for a specific reason (huge scale, very flexible data, caching).

**Self-check:** SQL vs NoSQL: when would you pick each? What does ACID stand for? Replication vs sharding?

---

## T15. ORM (Object-Relational Mapping)
**Study before:** JavaNote §17

- **The problem:** Java has objects, references, inheritance and collections; databases have tables, rows and foreign keys. This mismatch is called the **object-relational impedance mismatch**.
- **ORM:** a layer that maps between them so you work with objects and the ORM generates SQL.
- **JPA vs Hibernate:** specification vs implementation (like an interface and a class).
- **Persistence context:** Hibernate's "first-level cache" of entities loaded in the current transaction.
- **Entity states:** transient (new, not saved) → managed (tracked) → detached (transaction over) → removed.
- **Dirty checking:** changes to managed entities are saved automatically at commit.
- **Lazy loading:** related data is loaded on first access, which is the source of N+1 and `LazyInitializationException`.
- **Trade-offs:** less boilerplate vs hidden SQL and performance surprises. Alternatives for complex queries: plain SQL with `JdbcTemplate`, jOOQ.

**Self-check:** What problem does an ORM solve? JPA vs Hibernate? What is dirty checking?

---

## Part 5 – Architecture and Operations

## T16. Software Architecture
**Study before:** JavaNote §18 (and §23); revisit when planning the NBA project

- **Architecture:** the big decisions that are expensive to change later (how the system is split, how parts talk, where data lives).
- ★ **Coupling and cohesion:** aim for **low coupling** (parts don't depend heavily on each other) and **high cohesion** (things that change together live together).
- ★ **Separation of concerns:** each part has one job (HTTP handling, business rules, data access).
- ★ **Layered architecture:** presentation (controllers) → business (services) → data access (repositories).
- **Hexagonal architecture (Ports and Adapters) / Clean Architecture:** business logic in the center, independent of frameworks; databases, web and external APIs are "adapters" plugged into "ports" (interfaces). Your `NbaDataClient` interface is a port. (See the Hexagonal Architecture video in the note.)
- ★ **Monolith vs microservices:**

  | | Monolith | Microservices |
  |---|---|---|
  | Deploy | one unit | each service independently |
  | Pros | simple to build, test, deploy, debug | independent scaling and teams, technology freedom |
  | Cons | can become a "big ball of mud"; scales as a whole | network failures, data consistency, monitoring, much more operations work |

- **Modular monolith:** one deployable app with strict internal module boundaries. The sensible default for new projects, and the plan for your NBA tracker.
- **Domain-Driven Design (DDD):** model software around the business domain; *bounded contexts* often become modules or services. Know the name.

**Self-check:** Monolith vs microservices: when would you choose each? What is low coupling? What is a port in hexagonal architecture?

---

## T17. Environments and Configuration
**Study before:** JavaNote §18.5

- ★ **Environments:**
  - **local/dev:** your machine.
  - **test/CI:** automated tests.
  - **staging:** a copy of production for final checks.
  - **production:** real users.
- ★ **Configuration lives outside the code:** the same build runs everywhere; only config differs (database URLs, API keys, log levels).
- **Secrets** (passwords, API keys) never go into Git. Use environment variables or a secret manager (Vault, AWS Secrets Manager).
- **The Twelve-Factor App:** well-known principles for cloud apps. Highlights:
  - config in the environment
  - stateless processes
  - backing services (database, cache) treated as attached resources
  - dev/prod parity
  - logs written as a stream to stdout

**Self-check:** Why keep config out of the code? What is staging for? Where should an API key live?

---

## T18. Observability: Logs, Metrics, Traces
**Study before:** JavaNote §18.6 and §18.8

- **Logs:** timestamped records of events ("Imported 12 games"). Use levels and structured fields.
- **Metrics:** numbers over time (requests per second, error rate, response time, JVM memory). Tools: Prometheus + Grafana.
- **Traces:** the path of one request across services, with timings. Tools: OpenTelemetry, Jaeger, Zipkin.
- **Health checks:** an endpoint (`/actuator/health`) that tells the platform whether the app is alive and ready.
- **Alerting:** notify a human when metrics cross thresholds.
- **SLA / SLO:** a promised / targeted level of service, e.g. 99.9% availability ≈ 43 minutes of downtime a month.

**Self-check:** Logs vs metrics vs traces? What is a health check used for?

---

## T19. Security Fundamentals
**Study before:** JavaNote §19. Skim it already at §11.

- **CIA triad:** Confidentiality, Integrity, Availability.
- ★ **Authentication vs authorization:** who you are (401) vs what you may do (403).
- ★ **Encoding vs hashing vs encryption:**

  | | Reversible? | Purpose | Example |
  |---|---|---|---|
  | Encoding | yes, by anyone | format conversion, **not** security | Base64, URL encoding |
  | Hashing | no (one-way) | verify without storing the original | passwords (BCrypt), checksums |
  | Encryption | yes, with a key | keep data secret | TLS, encrypted disks |

- **Salt:** random data added to each password before hashing, so identical passwords get different hashes.
- **Symmetric vs asymmetric encryption:** one shared key (fast) vs a public/private key pair. TLS uses asymmetric encryption to agree on a symmetric key.
- **Digital signature:** proves who created data and that it wasn't changed. A JWT is **signed, not encrypted**: anyone can read it, nobody can forge it.
- **OAuth 2.0 / OpenID Connect:** OAuth2 lets an app access resources on a user's behalf ("allow app X to read your Google calendar"). OIDC adds login on top ("Sign in with Google").
- ★ **OWASP Top 10:** the best-known list of the most critical web risks. Know at least:
  - **Broken access control:** user A can see user B's data by changing an ID in the URL.
  - **Injection** (SQL injection): user input becomes part of a query. Prevent with parameterized queries.
  - **XSS:** injected JavaScript runs in other users' browsers. Prevent by escaping output, plus `HttpOnly` cookies.
  - **CSRF:** a malicious site makes your browser send authenticated requests. Prevent with CSRF tokens and `SameSite` cookies.
  - **Security misconfiguration**, **vulnerable dependencies**, **broken authentication**, **weak cryptography**.
- **Least privilege; defense in depth** (several layers of protection); keep dependencies updated.
- **GDPR (EU):** collect only what you need, explain why, allow deletion, protect personal data.

**Self-check:** Hashing vs encryption? Is Base64 encryption? What is SQL injection and how do you prevent it? Can anyone read a JWT?

---

## T20. Containers and Virtualization
**Study before:** JavaNote §22

- ★ **Virtual machine:** emulates a whole computer with its own OS. Heavy (GBs, minutes to boot).
- ★ **Container:** an isolated process sharing the host's OS kernel. Light (MBs, starts in seconds). Solves "it works on my machine".
- **Image vs container:** a template vs a running instance (like a class vs an object).
- **Layers:** images are built in cached layers, so put rarely changing steps first in a Dockerfile.
- **Registry:** where images are stored and shared (Docker Hub, GitHub Container Registry).
- **Containers are disposable:** data inside is lost when they're removed, so use **volumes** for databases.
- **Orchestration (Kubernetes):** runs containers across many machines and restarts, scales and updates them. Basic terms: *pod*, *deployment*, *service*. For a junior, knowing what it does is enough.

**Self-check:** VM vs container? Image vs container? Why do databases in Docker need a volume?

---

## T21. Concurrency Theory
**Study before:** JavaNote §25

- ★ **Process vs thread:** separate memory vs shared memory inside one process.
- **Concurrency vs parallelism:** dealing with many tasks at once (interleaving) vs literally running at the same time on several CPU cores.
- ★ **CPU-bound vs I/O-bound:** limited by computation (image processing) vs by waiting (HTTP calls, database). I/O-bound work benefits from many (virtual) threads; CPU-bound work from about as many threads as cores.
- ★ **Problems with shared state:**
  - **Race condition:** the result depends on timing (`count++`).
  - **Visibility:** one thread doesn't see another's write (`volatile`).
  - **Deadlock:** threads wait for each other forever.
  - **Starvation:** a thread never gets its turn.
- **Solutions:** avoid shared mutable state (immutability, stateless services), locks/`synchronized`, atomic variables, thread-safe collections, message passing.
- **Thread pool:** reuse a fixed number of threads instead of creating one per task.
- **Blocking vs non-blocking / synchronous vs asynchronous:** wait for the result vs continue and get notified (callbacks, futures).

**Self-check:** What is a race condition? Concurrency vs parallelism? Why are virtual threads good for I/O-bound work?

---

## T22. CI/CD
**Study before:** JavaNote §27.3. You'll set this up in milestone M1 of the NBA project.

- ★ **Continuous Integration (CI):** developers merge small changes often; every push automatically **builds and tests** the code, so integration problems are found within minutes.
- ★ **Continuous Delivery:** every change that passes the pipeline is **ready** to release; going to production is one button press.
- ★ **Continuous Deployment:** every passing change goes to production **automatically**, without a human step.
- **Pipeline:** an automated sequence such as checkout → build → unit tests → integration tests → static analysis → build Docker image → deploy to staging → deploy to production.
- **Artifact:** the output built **once** and promoted through environments (JAR, Docker image).
- **Deployment strategies:**
  - **Rolling:** replace instances one by one.
  - **Blue-green:** two environments, switch traffic all at once, easy rollback.
  - **Canary:** release to a small % of users first.
- **Rollback:** going back to the previous version quickly when something breaks.
- **Feature flags:** ship code switched off and turn it on later without redeploying.
- **Semantic versioning:** `MAJOR.MINOR.PATCH`, i.e. breaking change / new feature / bug fix (`2.4.1`).
- **Branching strategies:** trunk-based development (short-lived branches, merge daily, the CI ideal) vs Git Flow (long-lived develop/release branches).

**Self-check:** CI vs continuous delivery vs continuous deployment? What is a pipeline? Blue-green vs canary?

---

## T23. How Software Teams Work
**Study before:** JavaNote §27

- **Software Development Life Cycle (SDLC):** requirements → design → implementation → testing → deployment → maintenance.
- **Waterfall vs Agile:** plan everything up front and deliver once vs deliver in small increments and adapt to feedback.
- ★ **Scrum:**
  - **Roles:** Product Owner (what to build), Scrum Master (process), developers.
  - **Events:** sprint (1–4 weeks), sprint planning, daily stand-up, sprint review (demo), retrospective (how to improve).
  - **Artifacts:** product backlog, sprint backlog, increment.
- **Kanban:** continuous flow on a board (To do → In progress → Review → Done) with limits on work in progress.
- ★ **User story:** "As a *user*, I want *to follow players*, so that *I see their stats every morning*", plus **acceptance criteria** (testable conditions).
- **Estimation:** story points (relative effort) or time; it's always uncertain.
- **Definition of Done:** shared checklist (code, tests, review, docs, deployed).
- **Technical debt:** shortcuts that make future changes slower; pay it back on purpose.
- **Code review:** catch bugs, share knowledge, keep the style consistent. Review the code, not the person.

**Self-check:** What happens in a sprint retrospective? Write a user story for your NBA app. What is technical debt?

---

## Part 6 – The Bigger Picture

## T24. Scalability and Distributed Systems
**Study before:** JavaNote §28 and while designing the NBA project

- ★ **Vertical vs horizontal scaling:** a bigger machine vs more machines.
- ★ **Stateless services** make horizontal scaling easy: any instance can handle any request.
- **Load balancer:** spreads traffic across instances and removes unhealthy ones.
- ★ **Caching:** keep frequently read data in fast storage (in-memory, Redis, CDN for static files). The hard part is **invalidation**: knowing when cached data is stale.
- **Database scaling:** indexes first, then read replicas, then sharding.
- **Asynchronous messaging / event-driven architecture:** services communicate through a **message queue / broker** (RabbitMQ, Kafka). The sender doesn't wait; work is buffered and processed independently.
- **Rate limiting:** cap requests per user/IP to protect the system.
- **CAP theorem:** when the network splits (Partition), a distributed system must choose between **Consistency** (everyone sees the same data) and **Availability** (every request gets an answer).
- **Eventual consistency:** replicas become consistent *after a while*.
- ★ **Retries need idempotency:** a timed-out request may have succeeded, so repeating it must be safe.
- **Single point of failure:** one component whose failure takes everything down. Avoid it with redundancy.
- **Availability "nines":** 99% ≈ 3.65 days of downtime a year, 99.9% ≈ 8.8 hours, 99.99% ≈ 53 minutes.

**Self-check:** Vertical vs horizontal scaling? Why is caching hard? Why do retries require idempotent operations?

---

## T25. Cloud Basics
**Study before:** JavaNote §28; when deploying the NBA project (milestone M6)

- **Cloud:** renting computing resources on demand instead of owning servers; pay for what you use.
- **IaaS / PaaS / SaaS:** you manage virtual machines (AWS EC2) / you deploy code and the platform runs it (Heroku-style platforms, AWS Elastic Beanstalk) / you just use finished software (Gmail).
- **Serverless:** functions run on demand and you never see servers (AWS Lambda).
- **Managed services:** the provider runs the database, queue, etc. for you (AWS RDS for PostgreSQL).
- **Regions and availability zones:** geographic locations and separate data centers inside them, used for latency and resilience.
- **AWS names worth recognizing:** EC2 (servers), S3 (file storage), RDS (databases), Lambda (functions), IAM (permissions), CloudWatch (monitoring). Azure and Google Cloud have equivalents.
- **Costs:** watch them. Set budget alerts, and shut down what you don't use.

**Self-check:** IaaS vs PaaS vs SaaS? What is a managed database? Why deploy to more than one availability zone?

---

## T26. Frontend, Backend and Fullstack
**Study before:** JavaNote §28 (frontend) and before adding a frontend to the NBA project

- **Frontend:** what runs in the user's browser. **HTML** (structure), **CSS** (styling), **JavaScript/TypeScript** (behavior).
- **DOM:** the browser's tree of page elements that JavaScript can read and change.
- **SPA (Single-Page Application, e.g. React):** loads once, then fetches JSON from APIs and updates the page without full reloads. **Server-side rendering:** the server sends ready HTML (better first load and SEO).
- **Backend:** server-side logic, data, security, integrations: your Spring Boot app.
- **How they talk:** HTTP + JSON through your REST API; CORS rules apply in the browser.
- **Fullstack:** comfortable on both sides. Most "fullstack Java" roles are Java backend + React/Angular.
- **JavaScript tooling:** npm/Bun (packages, running scripts), bundlers (Vite), transpilers (TypeScript, Babel).

**Self-check:** What does a browser do with HTML, CSS and JS? SPA vs server-side rendering? How does a React app get data from a Spring API?

---

## T27. Soft Skills
**Study before:** applying for jobs (JavaNote §29). Practice all the way through.

- ★ **English:** read documentation in English, and practise describing your project out loud in English.
- ★ **Explaining trade-offs:** "I chose PostgreSQL over MongoDB because my data is relational and I need transactions; the downside is…". Interviewers value this more than memorized definitions.
- ★ **Breaking problems down:** split a big task into small, testable steps (exactly what the NBA project milestones do).
- **Asking good questions:** what you're trying to do, what you tried, what you expected, what actually happened (with the error message).
- **Reading documentation and error messages** before searching; using AI tools critically and understanding everything you commit.
- **Receiving feedback:** code review comments are about the code, not you.
- **Behavioral interview questions** ("Tell me about a difficult problem you solved"): answer with **STAR**: Situation, Task, Action, Result.
- **Learning how to learn:** consistent practice (the note's 4 × 1.5 h a week), building things, explaining concepts to someone else.

**Self-check:** Tell the story of your NBA project in English in 2 minutes. Describe one technical trade-off you made, using STAR.

---

## Before You Apply: Final Review
Go through every ★ in this file and answer its self-check questions out loud, without notes. Then do the same for the interview questions in JavaNote §29.

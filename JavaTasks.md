# Java – Checkpoint Tasks

> Practice tasks that go with [`JavaNote.md`](JavaNote.md). There's a **checkpoint** every few sections. Do it before you move on.
>
> **How to use it**
> - Each checkpoint has **tasks** (🟢 easy · 🟡 medium · 🔴 hard) and a **self-check quiz**.
> - Try every task **without looking at the note first**. Open the note only once you're stuck, and open the 💡 hints last.
> - A task is done when it meets every point under **Done when**, and from Checkpoint 2 on, that includes passing tests.
> - Quiz answers are in the note section shown in brackets. Answer out loud or in writing first, then check.
> - Pass mark: all 🟢 + 🟡 tasks done and at least 80% of the quiz right. 🔴 tasks are a bonus, but do them before interviews.

---

## Table of Contents

1. [Checkpoint 1 – Java Basics (§3)](#checkpoint-1--java-basics-3)
2. [Checkpoint 2 – Unit Tests (§4)](#checkpoint-2--unit-tests-4)
3. [Checkpoint 3 – OOP (§5)](#checkpoint-3--oop-5)
4. [Checkpoint 4 – Collections, Generics, Streams (§6–7)](#checkpoint-4--collections-generics-streams-67)
5. [Checkpoint 5 – Exceptions and Your Own ArrayList (§8–9)](#checkpoint-5--exceptions-and-your-own-arraylist-89)
6. [Checkpoint 6 – JSON and HTTP (§10–11)](#checkpoint-6--json-and-http-1011)
7. [Checkpoint 7 – Spring and MongoDB (§12–13)](#checkpoint-7--spring-and-mongodb-1213)
8. [Checkpoint 8 – Git and Spock (§14–15)](#checkpoint-8--git-and-spock-1415)
9. [Checkpoint 9 – SQL and JPA (§16–17)](#checkpoint-9--sql-and-jpa-1617)
10. [Checkpoint 10 – Spring Boot, Security, Testing (§18–20)](#checkpoint-10--spring-boot-security-testing-1820)
11. [Checkpoint 11 – Maven and Docker (§21–22)](#checkpoint-11--maven-and-docker-2122)
12. [Checkpoint 12 – Clean Code and Algorithms (§23–24)](#checkpoint-12--clean-code-and-algorithms-2324)
13. [Checkpoint 13 – Concurrency and Modern Java (§25–26)](#checkpoint-13--concurrency-and-modern-java-2526)
14. [Final Boss – Capstone](#final-boss--capstone)
15. [Score Sheet](#score-sheet)

---

## Checkpoint 1 – Java Basics (§3)

**Rules:** only what you know from §3: primitives, `String`, methods, loops, `switch`, arrays. No collections, no streams.

### Tasks

**1.1 🟢 FizzBuzz, parameterized**
Write `static String fizzBuzz(int n)` that returns `"Fizz"` for multiples of 3, `"Buzz"` for multiples of 5, `"FizzBuzz"` for both, and otherwise the number as a string. Print the results for 1..100 from `main`.
- Done when: `fizzBuzz(15)` → `"FizzBuzz"`, `fizzBuzz(7)` → `"7"`.

**1.2 🟢 Min, max, average**
`static int min(int[] a)`, `static int max(int[] a)`, `static double average(int[] a)`.
- Done when: `average(new int[]{1, 2})` returns `1.5` and not `1.0`. You can explain why you get `1.0` if you're careless.

**1.3 🟢 Day name with `switch`**
`static String dayName(int day)` turns 1→`"Monday"` … 7→`"Sunday"`, and anything else into `"Unknown"`. Write it **twice**: once with the old `switch` + `break`, once with the arrow `switch` expression.

**1.4 🟡 Count vowels and consonants**
`static int[] countLetters(String s)` returns `{vowels, consonants}` and ignores digits, spaces and punctuation. It must be case-insensitive.
- Done when: `countLetters("Hello, World!")` → `{3, 7}`.

**1.5 🟡 Prime numbers**
`static boolean isPrime(int n)` and `static int[] primesUpTo(int n)`.
- Done when: `isPrime(1)` is `false`, `isPrime(2)` is `true`, and the loop in `isPrime` only goes up to `√n`.

**1.6 🟡 2D array: multiplication table**
`static int[][] multiplicationTable(int n)` builds an `n × n` table, and `static void printTable(int[][] t)` prints it with aligned columns (`String.format("%4d", ...)`).

**1.7 🟡 Second largest**
`static int secondLargest(int[] a)` in **one pass**, without sorting.
- Done when: `{5, 5, 3}` → `3` (duplicates of the max don't count).

**1.8 🔴 Rotate an array**
`static void rotateRight(int[] a, int k)` rotates **in place**: `{1,2,3,4,5}`, `k=2` → `{4,5,1,2,3}`. It must handle `k > a.length` and `k = 0`.

<details><summary>💡 Hint for 1.8</summary>

Reverse the whole array, then reverse the first `k` elements, then the rest. Use `k = k % a.length` first.
</details>

**1.9 🔴 Spiral matrix**
`static int[] spiral(int[][] m)` reads a matrix in spiral order: `{{1,2,3},{4,5,6},{7,8,9}}` → `{1,2,3,6,9,8,7,4,5}`. It must work for non-square matrices too.

### Self-check quiz
1. What are the 8 primitive types, and what is the default value of an `int` field vs. a local `int` variable? (§3.2, §3.4)
2. Why does `0.1 + 0.2 == 0.3` return `false`? (§3.2)
3. What's the difference between `==` and `.equals()` for `String`? (§3.2)
4. What does `final` mean on a local variable? (§3.4)
5. Where is a variable declared inside a `for` loop visible? (§3.5)
6. What happens in an old-style `switch` if you forget `break`? (§3.7)
7. What's the difference between `break` and `continue`? (§3.8)
8. What happens if you do `int[] b = a; b[0] = 99;`? How do you make a real copy? (§3.9)

---

## Checkpoint 2 – Unit Tests (§4)

**Rules:** a Gradle project with JUnit 5. From now on, **every task has tests**.

### Tasks

**2.1 🟢 Test your Checkpoint 1**
Move the Checkpoint 1 functions into `src/main/java` and write tests for them in `src/test/java`. Have at least one test for a normal case and one for an edge case (an empty array, `0`, a negative number).

**2.2 🟢 `@ParameterizedTest`**
Rewrite the `isPrime` tests as one `@ParameterizedTest` with `@CsvSource`, for example `"2, true"`, `"4, false"`, `"1, false"`, `"97, true"`.

**2.3 🟡 Test for exceptions**
`static long factorial(int n)` throws `IllegalArgumentException` for `n < 0`. Test it with `assertThrows`, and also check the exception message.

**2.4 🟡 Anagram checker**
`static boolean isAnagram(String a, String b)` ignores case and spaces: `"Dormitory"` / `"Dirty room"` → `true`. Write the tests **first**, then the code.

**2.5 🟡 Roman numerals**
`static String toRoman(int n)` for 1..3999 and `static int fromRoman(String s)`. Write a test that checks `fromRoman(toRoman(i)) == i` for **every** `i` from 1 to 3999.

**2.6 🔴 Break your own code**
Take any function from 2.1–2.5 and add a bug to it on purpose (e.g. change `<` to `<=`). Does a test fail? If none does, your tests are too weak, so add the one that catches it. Repeat with 3 different bugs.

### Self-check quiz
1. What is Gradle for? What does `./gradlew test` do? (§4.2)
2. Why do you need `useJUnitPlatform()`? (§4.2)
3. Where does the code go, and where do the tests go? (§4.2)
4. What's the difference between `assertEquals(expected, actual)` and swapping the arguments? Why does the order matter? (§4.3)
5. What's an edge case? Name 3 for a function that takes an `int[]`. (§4.4)

---

## Checkpoint 3 – OOP (§5)

### Tasks

**3.1 🟢 `BankAccount`**
Fields: `owner`, `balance` (private). Methods: `deposit(double)`, `withdraw(double)`, `getBalance()`. Reject negative amounts, and don't allow the balance to go below 0 (throw `IllegalArgumentException` / `IllegalStateException`).
- Done when: you **can't** change `balance` from outside the class, and it has tests.

**3.2 🟢 Static counter**
Add `private static int accountsCreated` to `BankAccount` and give each new account an `id` from it (1, 2, 3, ...).

**3.3 🟡 Shapes: abstract class vs. interface**
- `abstract class Shape` with `abstract double area()` and `abstract double perimeter()`
- `Circle`, `Rectangle`, `Square extends Rectangle`
- A method `static double totalArea(Shape[] shapes)`
- Done when: you can explain why `Square extends Rectangle` is debatable (look up the Liskov principle, §23.2).

**3.4 🟡 `equals` and `hashCode`**
Class `Point(int x, int y)`. Override `equals`, `hashCode` and `toString`. Test that:
- `new Point(1,2).equals(new Point(1,2))` is `true`
- equal points have the same `hashCode`
- `toString()` → `"Point(1, 2)"`

**3.5 🟡 Interfaces: payments**
`interface PaymentMethod { boolean pay(double amount); }` with implementations `CreditCard` (has a limit), `PayPal` (has a balance) and `Blik` (always succeeds up to 10 000). A `Checkout` class takes a `PaymentMethod` **in its constructor** and never checks which concrete type it got.

**3.6 🔴 Library system**
Classes: `Book` (isbn, title, author), `Member` (id, name, max 3 borrowed books), `Library` (keeps books in an array that you resize yourself, no `ArrayList` yet). Operations: add a book, borrow, return, list the available books. Use packages: `library.model`, `library.service`.
- Done when: borrowing a 4th book or a book that's already borrowed fails with a clear message, and it has tests.

### Self-check quiz
1. Class vs. object, in one sentence each. (§5.1)
2. What does a constructor do if you don't write one? And if you write one with parameters? (§5.3)
3. Why private fields + getters instead of public fields? (§5.3)
4. Can a `static` method use `this`? Why not? (§5.4)
5. Order the access modifiers from most to least open. What does "package-private" mean? (§5.6)
6. Abstract class vs. interface: when do you choose which? (§5.7, §5.9)
7. What's the `equals`/`hashCode` contract, and what breaks in a `HashMap` if you override only `equals`? (§5.8)

---

## Checkpoint 4 – Collections, Generics, Streams (§6–7)

### Tasks

**4.1 🟢 Word frequency**
`static Map<String, Integer> wordCount(String text)` is case-insensitive and ignores punctuation.
- Done when: `"To be, or not to be"` → `{to=2, be=2, or=1, not=1}`.

**4.2 🟢 Remove duplicates, keep order**
`static <T> List<T> distinct(List<T> list)`: `[3,1,3,2,1]` → `[3,1,2]`. Write it once with a `Set` and a loop, and once with a stream.

**4.3 🟢 Generic `Pair<A, B>`**
A generic class with `getFirst()`, `getSecond()` and `swap()` (which returns `Pair<B, A>`).

**4.4 🟡 Car dealership with streams**
Using the `Car` class from §7.3 (brand, model, year, mileage, price), write with **streams only** (no loops):
- the average price per brand → `Map<String, Double>`
- the 3 cheapest cars made after 2018
- cars grouped by decade → `Map<Integer, List<Car>>` (2010, 2020, ...)
- all brands as one string, sorted and comma-separated: `"Audi, BMW, Toyota"`
- whether **any** car has mileage above 300 000

**4.5 🟡 Two Sum**
`static int[] twoSum(int[] nums, int target)` returns the indexes of two numbers that add up to `target`, in **O(n)** using a `HashMap`.

**4.6 🟡 Students and grades**
`record Student(String name, List<Integer> grades)`. With streams:
- the student with the highest average (`Optional<Student>`)
- the names of students with any grade below 3
- all grades flattened into one sorted list without duplicates (`flatMap`)

**4.7 🔴 LRU cache**
`class LruCache<K, V>` with a capacity, `get(K)` and `put(K, V)`. When it's full, it removes the least recently used entry. First write it with `LinkedHashMap` (look at `removeEldestEntry`), then explain how you would do it with a `HashMap` plus a doubly linked list.

### Self-check quiz
1. What problem do generics solve? What is type erasure? (§6.1)
2. `ArrayList` vs. `LinkedList`: the cost of `get(i)`, `add` at the end and `add` at the start? (§6.3)
3. How does `HashSet` know two elements are duplicates? (§6.4)
4. Explain step by step what `map.put(key, value)` does inside a `HashMap`. What is a collision? (§6.5)
5. What's a functional interface? Name 3 from `java.util.function`. (§7.1)
6. Intermediate vs. terminal operations. Why does a stream with no terminal operation do nothing? (§7.2)
7. `map` vs. `flatMap`? (§7.2)

---

## Checkpoint 5 – Exceptions and Your Own ArrayList (§8–9)

### Tasks

**5.1 🟢 Safe parse**
`static int parseOrDefault(String s, int def)` catches `NumberFormatException` and returns `def` instead.

**5.2 🟢 Custom exception**
Add `InsufficientFundsException` (checked) to `BankAccount` from 3.1. It must include the missing amount in its message: `"Missing 50.00 PLN"`.

**5.3 🟡 try-with-resources**
Read a text file line by line with `BufferedReader` and return the number of lines, words and characters (like `wc`). It must handle a missing file with a clear message, not a stack trace.

**5.4 🟡 Finish `MyArrayList<T>`**
Finish the skeleton from §9: `add`, `add(int index, T)`, `get`, `set`, `remove(int)`, `size`, `isEmpty`, `contains`, `indexOf`, `clear`. Throw `IndexOutOfBoundsException` for bad indexes.
- Done when: it has tests for every method, plus a test that adds 1 000 000 elements (this checks that `grow()` works).

**5.5 🔴 `Iterable`**
Make `MyArrayList<T> implements Iterable<T>` so that `for (T x : myList)` works. Bonus: throw `ConcurrentModificationException` if the list changes during iteration (look up how `modCount` works in the real `ArrayList`).

**5.6 🔴 `MyLinkedList<T>`**
A singly linked list with the same API. Then write a short comparison: which operations are faster than in `MyArrayList`, and why?

### Self-check quiz
1. Checked vs. unchecked: give 2 examples of each. (§8.1)
2. `Error` vs. `Exception`: should you catch `OutOfMemoryError`? (§8.1)
3. `throw` vs. `throws`? (§8.2)
4. When does `finally` **not** run? (§8.3)
5. What does try-with-resources need from a class? (§8.3)
6. Why does `ArrayList` grow by ~1.5× instead of +1? What's the amortized cost of `add`? (§9)

---

## Checkpoint 6 – JSON and HTTP (§10–11)

### Tasks

**6.1 🟢 Jackson round trip**
Serialize a `Car` and a `List<Car>` to JSON with `ObjectMapper`, then deserialize them back. Check that the result `equals` the original.

**6.2 🟢 `curl` drills**
Using `https://jsonplaceholder.typicode.com`:
- GET a post and show the **response headers**
- POST a new post with a JSON body
- PUT, PATCH and DELETE a post
- request a post that doesn't exist. What status code do you get?
Write down each command and the status code you got.

**6.3 🟡 Java HTTP client**
Use `java.net.http.HttpClient` to fetch `/users`, map it to `List<User>` with Jackson and print the users whose email ends with `.biz`.

**6.4 🟡 Design a REST API on paper**
Design the endpoints for a **to-do app** (users, lists, tasks). For each one, write down the method, the URL, the request body, the success status and 2 error statuses. Example: `POST /lists/{id}/tasks` → `201`, `400`, `404`.

**6.5 🔴 Tiny HTTP server**
Write a server with `com.sun.net.httpserver.HttpServer` (no Spring) that has `GET /hello?name=X` → `{"message":"Hello X"}` and returns `405` for any other method.

### Self-check quiz
1. What does `@JsonProperty` do? And `@JsonIgnore`? (§10)
2. Which HTTP methods are idempotent? Which are safe? (§11.2)
3. What do `200`, `201`, `204`, `400`, `401`, `403`, `404`, `409` and `500` mean? (§11.3)
4. What is the `Content-Type` header for, and what is `Accept` for? (§11.4)
5. What makes an API "RESTful"? Name 3 rules. (§11.5)
6. Why is `GET /deleteUser?id=5` bad design? (§11.5)

---

## Checkpoint 7 – Spring and MongoDB (§12–13)

### Tasks

**7.1 🟢 Hello controller**
`GET /api/greet/{name}?lang=pl|en` → `"Cześć, Max"` / `"Hello, Max"`. Use `@PathVariable` and `@RequestParam` with a default value.

**7.2 🟢 Headers and cookies**
An endpoint that returns the `User-Agent` header (`@RequestHeader`) and the value of a `theme` cookie (`@CookieValue`, optional).

**7.3 🟡 DI without annotations, then with them**
`NotificationService` depends on `MessageSender` (with `EmailSender` and `SmsSender` implementations).
- First wire everything by hand in `main` (`new`).
- Then do it with Spring: `@Service`, constructor injection, and `@Qualifier` or `@Primary` to pick the implementation.
- Done when: you can explain what the DI container did for you.

**7.4 🟡 Notes API with MongoDB**
Full CRUD on `/api/notes` (`title`, `content`, `tags`, `createdAt`), stored in a local MongoDB via `MongoRepository`. It also needs:
- `GET /api/notes?tag=java` (a derived query method)
- `404` when a note doesn't exist
- Done when: you've tested every endpoint with `curl` or an `.http` file.

**7.5 🔴 Mini project on GitHub**
Turn 7.4 into a repo with a README (how to run it, example requests). This is the 🎯 item from the §31 checklist.

### Self-check quiz
1. What's a bean? Who creates it? (§12.1, §12.2)
2. Why constructor injection over `@Autowired` on fields? (§12.1)
3. `@Component` vs. `@Service` vs. `@Repository` vs. `@Controller`? (§12.2)
4. When do you use `@Bean` in a `@Configuration` class instead of `@Component`? (§12.3)
5. `@Controller` vs. `@RestController`? (§12.4)
6. Document database vs. relational database: one advantage and one disadvantage of each. (§13)

---

## Checkpoint 8 – Git and Spock (§14–15)

### Tasks

**8.1 🟢 Git workflow**
In a practice repo: create a `feature/x` branch, make 3 commits, merge it into `main`, and check `git log --oneline --graph`.

**8.2 🟡 Make and fix a merge conflict**
Change the same line on two branches, merge them, resolve the conflict by hand and commit.

**8.3 🟡 Undo things**
Practise each of these and write down when you'd use it: `git restore`, `git reset --soft HEAD~1`, `git revert <hash>`, `git stash` / `git stash pop`, `git commit --amend`.

**8.4 🟡 First Spock spec**
Rewrite the `isPrime` and `toRoman` tests from Checkpoint 2 in Spock with `where:` tables.

**8.5 🔴 Spock with a mock**
Test `NotificationService` from 7.3 with a Spock `Mock()`, and check that `send` was called exactly once with the right argument (`1 * sender.send("...")`).

### Self-check quiz
1. Working tree vs. staging area vs. repository? (§14)
2. `merge` vs. `rebase`: when would you avoid rebasing? (§14)
3. `git reset` vs. `git revert` on a branch that's already pushed? (§14)
4. What do the `given/when/then/where` blocks mean in Spock? (§15.3)
5. Why are tests worth the time? Give 3 reasons. (§15.1)

---

## Checkpoint 9 – SQL and JPA (§16–17)

### Tasks

**9.1 🟢 Schema**
Write the DDL for `authors`, `books` (many-to-one to an author) and `members`, plus `loans` (member ↔ book, with `loaned_at` and `returned_at`). Use primary keys, foreign keys, `NOT NULL` and a `UNIQUE` isbn.

**9.2 🟡 10 queries**
Write the SQL for:
1. all books by a given author
2. the number of books per author, sorted descending
3. authors with more than 2 books (`HAVING`)
4. members who have never borrowed a book (`LEFT JOIN ... IS NULL`)
5. books that are currently borrowed
6. the most borrowed book of all time
7. the average loan length in days
8. members with an overdue loan (more than 30 days, not returned)
9. every author together with their newest book
10. an `UPDATE` that marks a loan as returned, inside a transaction

**9.3 🟡 Flyway + JPA**
Move the schema to `V1__init.sql` and map it with `@Entity`, `@ManyToOne` and `@OneToMany(mappedBy = ...)`. Set `ddl-auto=validate`.

**9.4 🟡 Repository methods**
Add `findByAuthorName`, a `@Query` for "currently borrowed", and a paginated `GET /books?page=0&size=10&sort=title`.

**9.5 🔴 Reproduce and fix N+1**
Turn on SQL logging, load all authors and access `author.getBooks()` for each. Count the queries. Fix it with `JOIN FETCH` or `@EntityGraph` and count again.

**9.6 🔴 The `@Transactional` trap**
Write a service where a method calls another `@Transactional` method in the **same** class, and show that the transaction rules don't apply. Then fix it.

### Self-check quiz
1. Primary key vs. foreign key vs. unique constraint? (§16.1)
2. `INNER` vs. `LEFT` vs. `RIGHT JOIN`? (§16.4)
3. `WHERE` vs. `HAVING`? (§16.5)
4. When does an index hurt? (§16.6)
5. What does each letter in ACID mean? (§16.7)
6. LAZY vs. EAGER: what's the default for `@ManyToOne` and for `@OneToMany`? (§17.2)
7. Explain N+1 and two ways to fix it. (§17.3)
8. Why doesn't `@Transactional` work on self-invocation? (§17.5)

---

## Checkpoint 10 – Spring Boot, Security, Testing (§18–20)

### Tasks

**10.1 🟢 DTOs + validation**
For the library API: `CreateBookRequest` (with `@NotBlank`, `@Size`, `@Pattern` for the ISBN) and `BookResponse`. Never return entities from controllers.

**10.2 🟡 Global error handler**
`@RestControllerAdvice` returning consistent JSON:
```json
{ "status": 400, "error": "Validation failed", "details": { "title": "must not be blank" }, "timestamp": "..." }
```
It must cover validation errors (`400`), not found (`404`) and anything else (`500`, without leaking the stack trace).

**10.3 🟡 Profiles and config**
`application-dev.yml` (H2 or local Postgres) and `application-prod.yml` (credentials from environment variables). Add a `@ConfigurationProperties` class for `library.max-loans`.

**10.4 🟡 Mockito unit tests**
Test `LoanService` with `@Mock` repositories: a successful loan, a book that's already borrowed, and a member at the limit. Use `verify(repo, never()).save(any())` where it makes sense.

**10.5 🟡 `@WebMvcTest`**
Controller tests with MockMvc: `201` + a `Location` header on create, `400` on invalid input, `404` on a missing book.

**10.6 🔴 Security**
Users with BCrypt passwords and two roles, `USER` and `ADMIN`. Anyone can `GET /books`, only `ADMIN` can `POST` or `DELETE`, and you need to be logged in to borrow. Write tests that prove you get `401` vs. `403` (`@WithMockUser`).

**10.7 🔴 Testcontainers**
An integration test that starts real PostgreSQL, runs the Flyway migrations and goes through the whole create → borrow → return flow.

**10.8 🔴 TDD kata**
Build a "late fee" feature with strict TDD (red → green → refactor): 0 PLN up to 30 days, 0.50 PLN for each day after that, capped at 50 PLN. Commit after every green step.

### Self-check quiz
1. Why DTOs instead of exposing entities? Name 3 reasons. (§18.2)
2. What does `@Valid` do, and what happens without it? (§18.3)
3. Where should secrets live, and where never? (§18.5)
4. `401` vs. `403`? (§19)
5. Why store passwords with BCrypt and not SHA-256? (§19)
6. `@Mock` vs. `@InjectMocks` vs. `@MockBean`? (§20.1, §20.2)
7. `@WebMvcTest` vs. `@SpringBootTest`: what does each one load? (§20.2, §20.3)
8. Why Testcontainers instead of H2 for integration tests? (§20.3)

---

## Checkpoint 11 – Maven and Docker (§21–22)

### Tasks

**11.1 🟢 Read a `pom.xml`**
Open a Spring Boot `pom.xml` and explain each part: `parent`, `groupId/artifactId/version`, `dependencies`, `scope`, `plugins`.

**11.2 🟢 Maven lifecycle**
Run `mvn clean`, `mvn test`, `mvn package` and `mvn verify`, and write down what each one did and what ended up in `target/`.

**11.3 🟡 Multi-stage Dockerfile**
Containerize the library API. The final image must be built on a JRE (not a JDK) image. Compare the image sizes with `docker images`.

**11.4 🟡 Docker Compose**
`docker compose up` starts the app + PostgreSQL. Data must survive `docker compose down` / `up` (use a volume), and the app must wait for the database (a `healthcheck` + `depends_on: condition`).

**11.5 🔴 CI pipeline**
A GitHub Actions workflow that runs the tests (including Testcontainers) on every push and builds the Docker image. Add a status badge to the README.

### Self-check quiz
1. Maven vs. Gradle: one difference that matters to you. (§21)
2. What do the `compile`, `test`, `provided` and `runtime` scopes mean? (§21)
3. Image vs. container? (§22)
4. Why use a multi-stage build? (§22.1)
5. Why does `localhost` in the app's config not reach the database container? What do you use instead? (§22.2)

---

## Checkpoint 12 – Clean Code and Algorithms (§23–24)

### Tasks

**12.1 🟢 Refactor this**
Clean up this code (naming, magic numbers, nesting, one responsibility per method):
```java
public double calc(List<Object[]> l, int t) {
    double r = 0;
    for (int i = 0; i < l.size(); i++) {
        if (l.get(i)[1] != null) {
            if ((int) l.get(i)[2] > 0) {
                if (t == 1) r += (double) l.get(i)[1] * (int) l.get(i)[2] * 0.77;
                else r += (double) l.get(i)[1] * (int) l.get(i)[2];
            }
        }
    }
    return r;
}
```
<details><summary>💡 Hint for 12.1</summary>

`Object[]` is a hidden class, so make it `record OrderLine(String name, double price, int quantity)`. `t == 1` and `0.77` look like "apply a 23% VAT deduction" or a discount, so give them a name (an enum or a constant). Use early `continue` or streams instead of nested `if`s.
</details>

**12.2 🟡 SOLID violations**
For each SOLID letter, write a small **bad** example and then the fixed version (5 pairs).

**12.3 🟡 Patterns**
- **Builder:** `Pizza.builder().size(L).cheese().ham().build()`
- **Strategy:** shipping cost (`Inpost`, `DPD`, `Pickup`) chosen at runtime
- **Factory:** `NotificationFactory.create("sms")`

**12.4 🟡 Algorithm drill (write each one, then give its Big-O)**
1. Binary search (iterative and recursive)
2. Valid parentheses `"({[]})"` with a stack
3. Reverse a linked list
4. The longest substring without repeating characters (sliding window)
5. Merge two sorted arrays
6. Find the first non-repeating character in a string
7. BFS on a grid: the shortest path from S to E, avoiding `#`

**12.5 🔴 Sorting**
Implement merge sort and quicksort. Compare them with `Arrays.sort` on 1 000 000 random ints (time them with `System.nanoTime`). Explain the results.

**12.6 🔴 LeetCode streak**
Solve 20 easy + 5 medium problems (arrays, strings, hash maps, two pointers). For each one, note the Big-O and one alternative approach.

### Self-check quiz
1. Name 5 clean code rules. (§23.1)
2. Explain each letter of SOLID with one sentence and one example. (§23.2)
3. Where does Spring itself use Proxy, Singleton and Template Method? (§23.3)
4. Big-O of `HashMap.get`, `ArrayList.get`, `LinkedList.get` and `TreeMap.get`? (§24.1, §24.2)
5. When is O(n log n) better than O(n²), in practice? (§24.1)
6. When do you use two pointers vs. a sliding window vs. a hash map? (§24.3)

---

## Checkpoint 13 – Concurrency and Modern Java (§25–26)

### Tasks

**13.1 🟢 Show a race condition**
Two threads each increment a shared `int` 1 000 000 times. Print the result (it won't be 2 000 000). Fix it 3 ways: `synchronized`, `AtomicInteger` and a `ReentrantLock`.

**13.2 🟡 ExecutorService**
Download 10 URLs (or simulate it with `Thread.sleep`) on a fixed thread pool of 4. Measure the total time vs. doing it sequentially, and shut the pool down properly.

**13.3 🟡 CompletableFuture**
Get a user's profile and their orders in parallel (2 fake slow calls), combine them with `thenCombine`, and handle a failure with `exceptionally`.

**13.4 🟡 Virtual threads**
Start 100 000 tasks that each sleep 1 s, first with `newFixedThreadPool(200)` and then with `newVirtualThreadPerTaskExecutor()`. Compare the times.

**13.5 🟡 Modern Java refactor**
Rewrite the shapes from 3.3 using:
- `sealed interface Shape permits Circle, Rectangle, Square`
- `record`s for each shape
- a `switch` with pattern matching to compute the area (no `abstract` method)
- Done when: the compiler complains if you add a new shape and forget a case.

**13.6 🟡 Optional, done right**
Rewrite this without `isPresent()` / `get()`:
```java
Optional<User> u = repo.findById(id);
if (u.isPresent()) {
    if (u.get().getEmail() != null) return u.get().getEmail().toLowerCase();
}
return "unknown";
```

**13.7 🔴 Producer–consumer**
A producer creates orders and 3 consumers process them using a `BlockingQueue`. Stop everything cleanly with a "poison pill".

### Self-check quiz
1. What is a race condition? A deadlock? (§25.1, §25.5)
2. What does `volatile` guarantee, and what does it **not** guarantee? (§25.5)
3. Why use an `ExecutorService` instead of `new Thread()`? (§25.2)
4. When do virtual threads help, and when don't they? (§25.4)
5. Where should you **not** use `Optional`? (§26.1)
6. `record`: what do you get for free, and what can't it do? (§26.2)
7. What does `sealed` give you together with `switch`? (§26.2)

---

## Final Boss – Capstone

Build the project from [`CAR_NEWS_TRACKER_PLAN.md`](CAR_NEWS_TRACKER_PLAN.md), or another project of the same size. It's done when you can tick **all** of these:

- [ ] Spring Boot + PostgreSQL + Flyway
- [ ] DTOs, validation, a global error handler
- [ ] Spring Security with roles
- [ ] Unit tests (Mockito) + controller tests (MockMvc) + integration tests (Testcontainers)
- [ ] At least one feature built with TDD
- [ ] A scheduled job (`@Scheduled`) that fetches data from outside (RSS feeds or an external API)
- [ ] Dockerfile + `docker compose up` starts everything
- [ ] GitHub Actions runs the tests on every push
- [ ] Swagger UI is available
- [ ] A README with a description, how to run it, example requests and the architecture
- [ ] **Mock interview:** explain every decision in the project out loud, in English, in 10 minutes

### 🎲 Optional side quest
Once the capstone is done, build [`NBA_PROJECT_PLAN.md`](NBA_PROJECT_PLAN.md) for fun. It uses the same patterns, so see how much faster you build it the second time. Use the same checklist above.

---

## Score Sheet

Fill this in as you go. Write down the date and quiz score, and come back to anything under 80%.

| Checkpoint | 🟢 done | 🟡 done | 🔴 done | Quiz % | Date | Retry needed? |
|---|---|---|---|---|---|---|
| 1 – Basics | 3/3 | 4/4 | 2/2 | 63% (5/8); retry round 60% (3/5) | 2026-11-28 | Yes: compile errors stop the whole file, shallow copy (`clone()` on `int[][]`), why locals have no default |
| 2 – Unit tests | /2 | /3 | /1 | | | |
| 3 – OOP | /2 | /3 | /1 | | | |
| 4 – Collections & streams | /3 | /3 | /1 | | | |
| 5 – Exceptions & ArrayList | /2 | /2 | /2 | | | |
| 6 – JSON & HTTP | /2 | /2 | /1 | | | |
| 7 – Spring & MongoDB | /2 | /2 | /1 | | | |
| 8 – Git & Spock | /1 | /3 | /1 | | | |
| 9 – SQL & JPA | /1 | /3 | /2 | | | |
| 10 – Boot, Security, Testing | /1 | /4 | /3 | | | |
| 11 – Maven & Docker | /2 | /2 | /1 | | | |
| 12 – Clean code & algorithms | /1 | /3 | /2 | | | |
| 13 – Concurrency & modern Java | /1 | /5 | /1 | | | |
| 🏆 Capstone | | | | | | |

# Java – Complete Learning Guide

> Based on `JavaNote.docx`. Every topic from the note has a short explanation, a code example and the most common pitfalls.
> Topics are in the same order as the note, which is the order to learn them in.
>
> 📘 **Theory:** the non-coding knowledge (what an API, CI/CD or a container is, and so on) lives in [`theory.md`](theory.md). The **📘 Theory first** notes at the start of sections tell you what to read before that section.
>
> 🏋️ **Practice:** test yourself with the checkpoint tasks in [`JavaTasks.md`](JavaTasks.md), one checkpoint every few sections.
>
> | Finish section… | …then do |
> |---|---|
> | §3 Java Basics | [Checkpoint 1](JavaTasks.md#checkpoint-1--java-basics-3) |
> | §4 Unit Tests | [Checkpoint 2](JavaTasks.md#checkpoint-2--unit-tests-4) |
> | §5 OOP | [Checkpoint 3](JavaTasks.md#checkpoint-3--oop-5) |
> | §7 Lambdas and Streams | [Checkpoint 4](JavaTasks.md#checkpoint-4--collections-generics-streams-67) |
> | §9 Your Own ArrayList | [Checkpoint 5](JavaTasks.md#checkpoint-5--exceptions-and-your-own-arraylist-89) |
> | §11 HTTP and REST | [Checkpoint 6](JavaTasks.md#checkpoint-6--json-and-http-1011) |
> | 🚗 Checkpoint 6 done | Start the Car News Tracker with [M0 – Feed spike](CAR_NEWS_TRACKER_PLAN.md#12-milestones) |
> | §13 MongoDB | [Checkpoint 7](JavaTasks.md#checkpoint-7--spring-and-mongodb-1213) |
> | §15 Groovy and Spock | [Checkpoint 8](JavaTasks.md#checkpoint-8--git-and-spock-1415) |
> | §17 JPA and Hibernate | [Checkpoint 9](JavaTasks.md#checkpoint-9--sql-and-jpa-1617) |
> | §20 Mockito and Integration Tests | [Checkpoint 10](JavaTasks.md#checkpoint-10--spring-boot-security-testing-1820) |
> | §22 Docker | [Checkpoint 11](JavaTasks.md#checkpoint-11--maven-and-docker-2122) |
> | §24 Algorithms | [Checkpoint 12](JavaTasks.md#checkpoint-12--clean-code-and-algorithms-2324) |
> | §26 Modern Java | [Checkpoint 13](JavaTasks.md#checkpoint-13--concurrency-and-modern-java-2526) |
> | §27 Working Like a Professional | [Final Boss – Capstone](JavaTasks.md#final-boss--capstone) |

---

## Table of Contents

0. [Mindset](#0-mindset)
1. [Environment: JDK and IntelliJ](#1-environment-jdk-and-intellij)
2. [Courses and Books](#2-courses-and-books)
3. [Java Basics](#3-java-basics)
4. [Exercises + Unit Tests (Gradle, JUnit 6)](#4-exercises--unit-tests-gradle-junit-6)
5. [Object-Oriented Programming (OOP)](#5-object-oriented-programming-oop)
6. [Collections and Generics](#6-collections-and-generics)
7. [Functional Java: Lambdas and the Stream API](#7-functional-java-lambdas-and-the-stream-api)
8. [Exceptions](#8-exceptions)
9. [Exercise: Your Own ArrayList](#9-exercise-your-own-arraylist)
10. [JSON](#10-json)
11. [HTTP and REST](#11-http-and-rest)
12. [Spring](#12-spring)
13. [MongoDB](#13-mongodb)
14. [Git](#14-git)
15. [Testing: Groovy and Spock](#15-testing-groovy-and-spock)

**Added – not in the original note, but expected from a junior Java developer:**

16. [SQL and Relational Databases](#16-sql-and-relational-databases)
17. [JPA, Hibernate and Spring Data JPA](#17-jpa-hibernate-and-spring-data-jpa)
18. [Spring Boot in Practice](#18-spring-boot-in-practice)
19. [Spring Security Basics](#19-spring-security-basics)
20. [Mockito and Integration Tests](#20-mockito-and-integration-tests)
21. [Maven](#21-maven)
22. [Docker and Docker Compose](#22-docker-and-docker-compose)
23. [Clean Code, SOLID and Design Patterns](#23-clean-code-solid-and-design-patterns)
24. [Algorithms, Data Structures and Big-O](#24-algorithms-data-structures-and-big-o)
25. [Concurrency Basics](#25-concurrency-basics)
26. [Modern Java Features and Optional](#26-modern-java-features-and-optional)
27. [Working Like a Professional](#27-working-like-a-professional)

**Wrap-up:**

28. [What's Next?](#28-whats-next)
29. [Interview Questions with Answers](#29-interview-questions-with-answers)
30. [Resources: Books, Videos, Links](#30-resources-books-videos-links)
31. [Progress Checklist](#31-progress-checklist)

---

## 0. Mindset

> "You don't recognize a programmer by the fact that their code works, but by what they do when it doesn't." — Jan Łuka, Senior Java Developer (quote from the note)

- **Consistency beats bursts.** At least **4 times a week, 1.5 hours each**. Half an hour three times a week won't get you there.
- **Debugging is a skill.** When something breaks: read the whole error message, check the line number, set a breakpoint in IntelliJ, narrow the problem down, and only then search online.
- **Write code, don't just watch courses.** Finish every topic in this guide with a small program or a test.

---

## 1. Environment: JDK and IntelliJ

> 📘 **Theory first:** [T1 How a Program Runs](theory.md#t1-how-a-program-runs) · [T2 The Terminal and OS Basics](theory.md#t2-the-terminal-and-operating-system-basics) — what the JDK/JVM actually do, and what `PATH` and `JAVA_HOME` are before you set them.

The **JDK (Java Development Kit)** contains the compiler (`javac`), the virtual machine launcher (`java`) and the standard library.

| Term | What it is |
|---|---|
| **JDK** | Tools for writing and running programs (includes the JRE) |
| **JRE** | Runtime only (JVM + libraries) |
| **JVM** | The virtual machine that executes bytecode (`.class` files) |
| **LTS** | Long Term Support versions, maintained for years: **17, 21** (and newer LTS releases) |

**Installation:**
1. Download OpenJDK 17 or 21: [Adoptium (Eclipse Temurin)](https://adoptium.net/) or [Amazon Corretto](https://aws.amazon.com/corretto/).
2. Download [IntelliJ IDEA Community](https://www.jetbrains.com/idea/download/).
3. Set `JAVA_HOME` (macOS, zsh) by adding this to `~/.zshrc`:
   ```bash
   export JAVA_HOME=$(/usr/libexec/java_home -v 21)
   export PATH="$JAVA_HOME/bin:$PATH"
   ```
   Check: `java -version` and `javac -version`.
4. In IntelliJ: *File → Project Structure → SDK* and select the installed JDK.

**Hello World:**
```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
```
Compile and run from the terminal: `javac Main.java && java Main`.

---

## 2. Courses and Books

- Free course: <https://www.udemy.com/course/java-tutorial/>
- Book: **Core Java** (Polish edition: *Java. Podstawy*), Cay S. Horstmann. Get a recent edition (11th or 12th, covering Java 11/17+).

---

## 3. Java Basics

> 📘 **Theory first:** [T3 Numbers and Text Inside a Computer](theory.md#t3-numbers-and-text-inside-a-computer) · [T4 Memory: Stack, Heap and GC](theory.md#t4-memory-stack-heap-and-garbage-collection) — why `int` overflows, why `double` is imprecise, and where variables and objects live in memory.

### 3.1 Comments
```java
// single-line comment
/* multi-line
   comment */
/**
 * Javadoc – documentation for a method/class.
 * @param a the first number
 * @return the sum
 */
```

### 3.2 Primitive Types and String

| Type | Size | Range / notes | Example |
|---|---|---|---|
| `byte` | 8 bit | -128 … 127 | `byte b = 10;` |
| `short` | 16 bit | -32,768 … 32,767 | `short s = 1000;` |
| `int` | 32 bit | about ±2.1 billion (default for whole numbers) | `int i = 42;` |
| `long` | 64 bit | very large numbers, `L` suffix | `long l = 10_000_000_000L;` |
| `float` | 32 bit | floating point, `f` suffix | `float f = 3.14f;` |
| `double` | 64 bit | default for decimals | `double d = 3.14;` |
| `char` | 16 bit | a single Unicode character | `char c = 'A';` |
| `boolean` | – | `true` / `false` | `boolean ok = true;` |

> The note leaves out `short`, but there are **8** primitives. That's a common interview question.

**String** is a class, not a primitive. It is **immutable**: every "change" creates a new object.
```java
String s = "Java";
s.length();          // 4
s.charAt(0);         // 'J'
s.toUpperCase();     // "JAVA"
s.substring(1, 3);   // "av"
s.equals("Java");    // true  <- ALWAYS compare with equals
s == "Java";         // DON'T use == to compare String contents
```
Use `StringBuilder` to build strings in a loop:
```java
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 5; i++) sb.append(i);
String result = sb.toString(); // "01234"
```

**Pitfalls:**
- `int` / `int` is integer division: `5 / 2 == 2`. Use `5 / 2.0`.
- Overflow: `Integer.MAX_VALUE + 1` gives a negative number.
- `double` is not suitable for money (`0.1 + 0.2 != 0.3`). Use `BigDecimal`.

### 3.3 Functions (Methods), Arguments, Return Type
```java
//  modifier  static  return type  name  (parameters)
    public    static  int          add   (int a, int b) {
        return a + b;
    }

public static void greet(String name) {   // void = returns nothing
    System.out.println("Hi " + name);
}
```
Java passes arguments **by value**. For objects, the **reference** is copied, so a method can change the object's state but cannot replace the caller's variable.

#### Methods in depth (theory)

A **method** is a named block of code that does one job. Methods always live inside a class, which is why Java says "method" rather than "function". A method header answers up to six questions:

| Part | Question it answers | Required? |
|---|---|---|
| Access modifier (`public`, `private`, `protected`, none) | **Who** may call it? | no (default: same package) |
| `static` or nothing | Does it belong to the **class** or to an **object**? | no |
| Return type (`int`, `String`, `void`…) | **What** does it give back? | yes |
| Name | What is it **called**? | yes |
| Parameters | What **inputs** does it need? | yes (the list may be empty) |
| `throws …` | Which **checked exceptions** can it pass to the caller? (§8) | no |

**Access modifiers: who may call it**

| Modifier | Visible to | Use it for |
|---|---|---|
| `public` | every class, in any package | the "front door": what the class offers to others |
| `private` | only code inside the same class | internal helper steps |
| *(none)* | classes in the same package | internals shared within one package |
| `protected` | same package + subclasses | methods meant to be reused or overridden through inheritance (§5.7) |

Think of a car: the driver presses *start engine* (public), but *inject fuel* happens inside and must never be triggered directly (private). The less a class exposes, the more freely you can change its insides later without breaking other code. This is **encapsulation** (§5.3). Rule of thumb: start with `private` and widen access only when another class really needs it.

**`static`: class vs object**

- A **class** is a blueprint; an **object** is one concrete thing built from it with `new`, holding its own data (§5.1).
- An **instance method** (no `static`) belongs to an object. It is called on a specific object and can read and change that object's data: *this* car drives, *this* account withdraws money.
- A **static method** belongs to the class itself. It is called on the class name, needs no object, and therefore **cannot touch object data**: there is no "this" object to ask.
- Use `static` for methods that work only with their parameters: calculations, conversions, utilities (like `Math.max` or `Integer.parseInt`), and `main`.
- Don't use `static` when the method describes the behaviour of one particular thing and needs its state.
- `main` is static because the JVM starts the program before any objects exist. A static method can directly call only other static methods, which is why everything in §3 is `static`. From §5 on most of your methods will be instance methods. That's expected, not a mistake.
- The compiler error *"non-static method … cannot be referenced from a static context"* means you called an instance method from a static one (usually `main`) without an object.

**Return type: what comes back**

- `void` means the method returns nothing. It **does** something: prints, saves, changes an object.
- Any other type means the method **must** hand back a value of that type with `return` on every possible path. Otherwise you get *"missing return statement"*.
- `return` ends the method immediately. In a `void` method a bare `return` is used to exit early.
- Good habit (command–query separation): a method either **does** something (`void`, named like a command: *save*, *printReport*) or **answers** something (returns a value, named like a question or noun: *isEmpty*, *getPrice*). Avoid methods that do both.

**Name**

- camelCase, starting with a lowercase letter, usually a verb: *calculateTotal*, *sendEmail*, *isValid*.
- A good name makes a comment unnecessary. If you can't name a method clearly, it probably does too many things.

**Parameters and arguments**

- **Parameters** are the placeholders in the definition (type + name); **arguments** are the actual values passed in a call.
- A call must match the parameters in **number, type and order**.
- Parameters are local variables: they exist only while the method runs and hold **copies** of the arguments (pass-by-value, see above).
- **Overloading:** several methods may share a name if their parameter lists differ (in number or types). The compiler picks the best match. A different return type alone is **not** enough. `System.out.println` is overloaded for every type.

**Method signature**

The **signature** is the name + the parameter types (in order). It is what makes a method unique within a class. Return type, modifiers and parameter names are not part of it.

**How to design a method: ask in this order**

1. What does it need? → parameters
2. What does it give back? → return type or `void`
3. Does it need an object's own data? → yes: instance method; no: `static` is fine
4. Who outside this class must call it? → nobody: `private`; other classes: `public`

Keep methods short and focused on **one job**. If a method needs a comment saying "first it does X, then Y", it should probably be two methods.

### 3.4 Variables, Initialization, Constants
```java
int x;            // declaration
x = 5;            // initialization
int y = 10;       // declaration + initialization
var z = 15;       // Java 10+: type is inferred (int)

final double PI = 3.14159;                  // local constant
public static final int MAX_USERS = 100;   // class constant (UPPER_SNAKE_CASE)
```
Local variables **must** be initialized before use. Class fields get default values (`0`, `false`, `null`).

### 3.5 Block Scope
```java
int a = 1;
{
    int b = 2;      // b exists only inside this block
    System.out.println(a + b);
}
// System.out.println(b); // compile error: b doesn't exist here
```

### 3.6 Conditionals and Loops
```java
if (x > 0) { ... } else if (x == 0) { ... } else { ... }

for (int i = 0; i < 10; i++) { ... }          // classic
for (String s : list) { ... }                 // for-each
while (condition) { ... }                     // checks before each iteration
do { ... } while (condition);                 // runs at least once
```

### 3.7 switch-case
```java
// classic
switch (day) {
    case 1:
        System.out.println("Monday");
        break;            // without break, execution "falls through" to the next case
    default:
        System.out.println("Another day");
}

// modern (Java 14+): switch expression, no break needed
String name = switch (day) {
    case 1 -> "Monday";
    case 6, 7 -> "Weekend";
    default -> "Another day";
};
```

### 3.8 Breaking the Flow: break, continue
```java
for (int i = 0; i < 10; i++) {
    if (i == 3) continue; // skip this iteration
    if (i == 7) break;    // exit the loop
    System.out.println(i); // 0 1 2 4 5 6
}
```

### 3.9 Arrays
```java
int[] a = new int[5];             // [0,0,0,0,0]
int[] b = {1, 2, 3};              // initialize directly
int[][] m = new int[3][4];        // 2D: 3 rows, 4 columns
int[][] n = {{1, 2}, {3, 4}};

b.length;                         // 3 (a field, not a method!)
m[1][2] = 7;

// copying
int[] c = b;                      // NOT a copy, same array!
int[] d = b.clone();              // shallow copy
int[] e = Arrays.copyOf(b, b.length);
System.arraycopy(b, 0, a, 0, b.length);

System.out.println(Arrays.toString(b));     // [1, 2, 3]
System.out.println(Arrays.deepToString(n)); // [[1, 2], [3, 4]]
```
An array has a **fixed size**. Going out of bounds throws `ArrayIndexOutOfBoundsException`.

> 🏋️ **Checkpoint 1 – Java Basics (§3):** stop here and do the [Checkpoint 1 tasks](JavaTasks.md#checkpoint-1--java-basics-3) before you move on.

---

## 4. Exercises + Unit Tests (Gradle, JUnit 6)

> 📘 **Theory first:** [T5 Version Control](theory.md#t5-version-control) · [T6 Build Tools and Dependencies](theory.md#t6-build-tools-and-dependencies) · [T7 Testing Theory](theory.md#t7-testing-theory) — what a build tool and a dependency are, and why we test. Start using Git now (`git init`), not only at §14.

### 4.1 Exercise Links from the Note
- **Easier exercises:** <https://docs.google.com/document/d/1X642l0MiKHE8wHTnEHfYTxvY_405kAjPctv-J9wLWTE/edit?usp=sharing>
- **Next exercises (a bit harder):** <https://docs.google.com/document/d/14-WMrjo4TkjV5UWlw1cKRxSKd86Gi7btPz0iayIYTqA/edit?usp=sharing>
- Extra practice: <https://www.w3resource.com/java-exercises/basic/index.php>, <https://www.w3schools.com/java/exercise.asp?filename=exercise_syntax1>

Instruction: write every exercise as a function (parameterized where it makes sense) with a `return` statement or `println`.

### 4.2 Gradle and JUnit 6: Setup
- **Gradle** is a build tool: it compiles, runs, downloads libraries and runs tests.
- **JUnit** is a library for writing unit tests. **JUnit 6** (since September 2025) is the current version and needs **Java 17+**.

> **JUnit 5 vs 6:** the API you write tests with is called **Jupiter**, and it's the same in both (`@Test`, `assertEquals`, `org.junit.jupiter.api...`). Tutorials and courses for JUnit 5 still apply. What changed in 6: one version number for every JUnit part (JUnit 5 mixed Platform 1.x with Jupiter 5.x), Java 17 as the minimum, old deprecated APIs removed, and JUnit 4 support ("Vintage") deprecated. Many company projects still use JUnit 5, so in interviews "JUnit 5" and "JUnit 6" mean practically the same thing.

If there's no `build.gradle` in the root directory, create a new project in IntelliJ: *New Project → Build system: Gradle*.

`build.gradle`:
```groovy
plugins {
    id 'java'
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation platform('org.junit:junit-bom:6.1.3')   // BOM: sets one version for all JUnit parts
    testImplementation 'org.junit.jupiter:junit-jupiter'        // no version here: the BOM provides it
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}

test {
    useJUnitPlatform()   // without this, Gradle won't run JUnit tests!
}
```

**BOM (Bill of Materials):** a list of library versions that are known to work together. You import it once with `platform(...)`, then leave the version off each JUnit dependency. To upgrade JUnit later, you change one number. Check the newest version on <https://central.sonatype.com/artifact/org.junit/junit-bom>.

Directory layout:
```
src/
├── main/java/Algorithms.java        <- code
└── test/java/AlgorithmsTest.java    <- tests
```
Run tests: `./gradlew test`, or the green arrow in IntelliJ.

### 4.3 Example: Code + Tests
```java
// src/main/java/Algorithms.java
public class Algorithms {

    public static int[] bubbleSort(int[] arr) {
        int[] a = arr.clone();
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int tmp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return a;
    }

    public static String toBinary(int n) {
        if (n == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append(n % 2);
            n /= 2;
        }
        return sb.reverse().toString();
    }

    public static boolean isPalindrome(String s) {
        String clean = s.toLowerCase().replaceAll("[^\\p{L}\\p{N}]", ""); // keep only letters and digits
        int left = 0, right = clean.length() - 1;
        while (left < right) {
            if (clean.charAt(left++) != clean.charAt(right--)) return false;
        }
        return true;
    }

    public static int[] reverse(int[] arr) {
        int[] r = new int[arr.length];
        for (int i = 0; i < arr.length; i++) r[i] = arr[arr.length - 1 - i];
        return r;
    }
}
```

```java
// src/test/java/AlgorithmsTest.java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AlgorithmsTest {

    @Test
    void shouldSortArray() {
        assertArrayEquals(new int[]{1, 2, 3, 5}, Algorithms.bubbleSort(new int[]{5, 3, 1, 2}));
    }

    @Test
    void shouldHandleEmptyArray() {
        assertArrayEquals(new int[]{}, Algorithms.bubbleSort(new int[]{}));
    }

    @Test
    void shouldConvertDecimalToBinary() {
        assertEquals("1010", Algorithms.toBinary(10));
        assertEquals("0", Algorithms.toBinary(0));
    }

    @Test
    void shouldDetectPalindrome() {
        assertTrue(Algorithms.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(Algorithms.isPalindrome("Java"));
    }

    @Test
    void shouldReverseArray() {
        assertArrayEquals(new int[]{3, 2, 1}, Algorithms.reverse(new int[]{1, 2, 3}));
    }
}
```

**Key JUnit assertions:** `assertEquals`, `assertNotEquals`, `assertTrue`, `assertFalse`, `assertNull`, `assertArrayEquals`, `assertThrows(Exception.class, () -> ...)`.

**Good testing practices:**
- The test name says what is being checked: `shouldReturnZeroForEmptyArray`.
- Follow **Given / When / Then** (Arrange / Act / Assert).
- Test **edge cases**: 0, negative numbers, empty array, `null`, a single element.

More: <https://www.baeldung.com/junit-5> (section 5.1; written for JUnit 5 but the same for 6) · official guide: <https://docs.junit.org/current/user-guide/>.

### 4.4 Harder Exercises: Solution Sketches
```java
public static long fibonacci(int n) {          // iterative, O(n)
    if (n < 2) return n;
    long a = 0, b = 1;
    for (int i = 2; i <= n; i++) { long t = a + b; a = b; b = t; }
    return b;
}

public static int gcd(int a, int b) {         // Euclid's algorithm
    return b == 0 ? a : gcd(b, a % b);
}

public static String caesar(String text, int shift) {
    StringBuilder sb = new StringBuilder();
    for (char c : text.toCharArray()) {
        if (Character.isUpperCase(c)) sb.append((char) ('A' + (c - 'A' + shift % 26 + 26) % 26));
        else if (Character.isLowerCase(c)) sb.append((char) ('a' + (c - 'a' + shift % 26 + 26) % 26));
        else sb.append(c);
    }
    return sb.toString();
}

public static long factorial(int n) {
    if (n < 0) throw new IllegalArgumentException("n < 0");
    long r = 1;
    for (int i = 2; i <= n; i++) r *= i;
    return r;
}

public static boolean contains(int[] arr, int value) {
    for (int x : arr) if (x == value) return true;
    return false;
}

public static int reverseNumber(int n) {       // 123 -> 321, -45 -> -54
    int r = 0;
    while (n != 0) { r = r * 10 + n % 10; n /= 10; }
    return r;
}

public static double power(double base, int exp) {
    if (exp < 0) return 1 / power(base, -exp);
    double r = 1;
    for (int i = 0; i < exp; i++) r *= base;
    return r;
}
```
Write tests for each of these, including edge cases (e.g. `factorial(0) == 1`, `power(2, -1) == 0.5`, `gcd(0, 5) == 5`).

> 🏋️ **Checkpoint 2 – Unit Tests (§4):** stop here and do the [Checkpoint 2 tasks](JavaTasks.md#checkpoint-2--unit-tests-4) before you move on.

---

## 5. Object-Oriented Programming (OOP)

> 📘 **Theory first:** [T8 Programming Paradigms](theory.md#t8-programming-paradigms) — the four OOP pillars, so the code below has a "why".

### 5.1 Class vs Object
- A **class** is a template (the blueprint of a house).
- An **object** is a concrete instance (a built house), created with `new`.

### 5.2 Using Existing Classes
```java
LocalDate today = LocalDate.now();
Random random = new Random();
int n = random.nextInt(10);
String upper = "abc".toUpperCase();
```

### 5.3 Your Own Class: Constructors, Getters/Setters, Methods, Encapsulation
```java
public class Car {
    private final String brand;   // private fields = encapsulation
    private int mileage;

    public Car(String brand) {               // constructor
        this(brand, 0);                      // calls the other constructor
    }

    public Car(String brand, int mileage) {
        this.brand = brand;
        this.mileage = mileage;
    }

    public String getBrand() { return brand; }      // getter
    public int getMileage() { return mileage; }

    public void drive(int km) {                     // method with logic and validation
        if (km <= 0) throw new IllegalArgumentException("km must be positive");
        mileage += km;
    }
}
```
**Encapsulation:** you hide state (`private`) and only allow changes through methods that keep it valid. Don't generate setters for everything by reflex: `drive(km)` is better than `setMileage(x)`.

> Since Java 16, use a **record** for simple data carriers:
> `public record Point(int x, int y) {}` gives you a constructor, accessors `x()`/`y()`, `equals`, `hashCode` and `toString`.

### 5.4 Static Fields and Methods
```java
public class Counter {
    private static int count = 0;          // shared by ALL instances
    public Counter() { count++; }
    public static int getCount() { return count; }  // call it: Counter.getCount()
}
```
A `static` method has no access to `this` or instance fields.

### 5.5 Packages, import and static import
```java
package com.example.cars;            // first line of the file = package

import java.util.List;               // import a class
import java.util.*;                  // all classes in a package (avoid)
import static java.lang.Math.max;    // static import: use max(a, b) without "Math."
```

### 5.6 Access Modifiers

| Modifier | Class | Package | Subclass | Everywhere |
|---|:-:|:-:|:-:|:-:|
| `public` | ✅ | ✅ | ✅ | ✅ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| *(none)* package-private | ✅ | ✅ | ❌ | ❌ |
| `private` | ✅ | ❌ | ❌ | ❌ |

Rule: give the **smallest possible** access.

#### Is `private` safer than `protected`? (theory)

Yes. From most closed to most open: `private` → *(none)* → `protected` → `public`.

**A Java trap:** `protected` is *more* open than no modifier, not less. It does **not** mean "only subclasses". It means **same package + subclasses**, so any class in the same package can use a `protected` member, even if it isn't a subclass.

**What "safer" means:** it's not security against hackers. Modifiers don't hide anything from someone who has your compiled code. They protect your code **from misuse by other code, including your own code later**:
- The fewer places that can use something, the fewer places break when you change it.
- With `private`, you can rename, rewrite or delete it and check only one class.
- With `protected`, any subclass, even one written by someone else in another package, may depend on it. Changing it later is risky, so it must be designed carefully.

**When to use which:**
- **`private`** is the default for fields and helper methods. Start here.
- **`protected`** is for a class designed *on purpose* to be extended, when subclasses need that specific piece (§5.7). It's a deliberate choice, not a "middle ground".
- **Package-private (none)** is for internals shared by classes that work closely together in one package.
- **`public`** is for what the class officially offers to the rest of the program.

**Rule:** start with `private` and open access only when there's a real reason. Making something more open later is easy. Making it more closed later can break code that already uses it.

### 5.7 Inheritance and Abstract Classes
```java
public abstract class Vehicle {
    protected final String name;
    protected Vehicle(String name) { this.name = name; }
    public abstract int wheels();                 // no implementation
    public String describe() { return name + " has " + wheels() + " wheels"; }
}

public class Bike extends Vehicle {
    public Bike() { super("Bike"); }
    @Override
    public int wheels() { return 2; }
}
```
- Java has **single inheritance** for classes (one base class), but a class can implement many interfaces.
- **Polymorphism:** `Vehicle v = new Bike(); v.wheels();` calls the `Bike` version.
- **Warning from the note:** overusing inheritance is an anti-pattern. Prefer **composition** ("has a") over inheritance ("is a"): a `Car` *has* an `Engine`, rather than `Car extends Engine`.

### 5.8 The Object Class: toString, equals, hashCode
Every class inherits from `Object`.

```java
public class Person {
    private final String name;
    private final int age;
    // constructor...

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person p)) return false;
        return age == p.age && Objects.equals(name, p.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
```

**The equals/hashCode contract (guaranteed interview question):**
1. If `a.equals(b)`, then `a.hashCode() == b.hashCode()` **must** hold.
2. Equal `hashCode`s do **not** mean equal objects (collisions are allowed).
3. `equals` is reflexive, symmetric, transitive, consistent, and `x.equals(null) == false`.
4. **If you override `equals`, override `hashCode`.** Otherwise `HashSet`/`HashMap` "lose" objects: two equal objects land in different buckets.

### 5.9 Interfaces: What They're For and When to Use Them
An interface is a **contract**: it says *what* an object can do, not *how*.
```java
public interface PaymentMethod {
    void pay(BigDecimal amount);
}

public class CardPayment implements PaymentMethod {
    public void pay(BigDecimal amount) { /* ... */ }
}

public class PayPalPayment implements PaymentMethod {
    public void pay(BigDecimal amount) { /* ... */ }
}

// the code depends on the abstraction, not on a concrete class:
public void checkout(PaymentMethod method) { method.pay(new BigDecimal("99.99")); }
```
When to use them:
- when there can be **several implementations** (payments, repositories, notifications),
- to **separate layers** (e.g. a service doesn't know whether data lives in MongoDB or in memory),
- to easily **swap the implementation in tests** (mock, fake),
- interfaces can have `default` and `static` methods (Java 8+).

**Interface vs abstract class:** an abstract class can have state (fields) and a constructor, but you can extend only one. You can implement many interfaces, and they have no instance state.

### 5.10 OOP Exercises
Link from the note: <https://docs.google.com/document/d/1TJAA-X-bzFaM44GLtJ0AIdtXL5Y1CrO6Af2gkbrOQZ4/edit?usp=sharing>

> 🏋️ **Checkpoint 3 – OOP (§5):** stop here and do the [Checkpoint 3 tasks](JavaTasks.md#checkpoint-3--oop-5) before you move on.

---

## 6. Collections and Generics

### 6.1 Generics
```java
List<String> names = new ArrayList<>();   // <> diamond, type is inferred
names.add("Alice");
// names.add(5); // compile error: the type is enforced

public class Box<T> {                       // your own generic class
    private T value;
    public void set(T value) { this.value = value; }
    public T get() { return value; }
}
```
Generics give compile-time type safety and no casting. Collections can't hold primitives, so you use wrapper classes (`Integer`, `Double`); autoboxing handles the conversion.

### 6.2 Hierarchy
```
Iterable
 └─ Collection
     ├─ List   (ordered, duplicates OK)     → ArrayList, LinkedList
     ├─ Set    (no duplicates)              → HashSet, LinkedHashSet, TreeSet
     └─ Queue/Deque                         → ArrayDeque, LinkedList, PriorityQueue
Map (separate! key → value)                 → HashMap, LinkedHashMap, TreeMap
```

### 6.3 List: ArrayList vs LinkedList

| Operation | `ArrayList` (dynamic array) | `LinkedList` (doubly linked list) |
|---|---|---|
| `get(i)` | **O(1)** | O(n) |
| `add` at the end | amortized O(1) | O(1) |
| `add/remove` at start/middle | O(n) (shifting) | O(1) *if you already have the node*; finding it is O(n) |
| memory | small, contiguous block (cache-friendly) | large (each node holds 2 pointers) |

**In practice, almost always `ArrayList`.** For a queue/stack, use `ArrayDeque`.

### 6.4 Set: HashSet
```java
Set<String> set = new HashSet<>(List.of("a", "b", "a"));
set.size();        // 2
set.contains("a"); // true, O(1) on average
```
Order is **not** guaranteed. `LinkedHashSet` keeps insertion order, `TreeSet` sorts.

### 6.5 Map: HashMap and How the Hash Function Works
```java
Map<String, Integer> ages = new HashMap<>();
ages.put("Alice", 25);
ages.get("Alice");                  // 25
ages.getOrDefault("Bob", 0);        // 0
ages.containsKey("Alice");          // true
ages.merge("Alice", 1, Integer::sum); // 26
for (Map.Entry<String, Integer> e : ages.entrySet()) {
    System.out.println(e.getKey() + " = " + e.getValue());
}
```

**How HashMap works under the hood:**
1. Inside is an **array of buckets**, 16 by default.
2. For a key, `key.hashCode()` is computed, then its bits are mixed: `h ^ (h >>> 16)`.
3. Bucket index: `(n - 1) & hash`, effectively `hash % size`.
4. **Collision** (same bucket): entries go into a list inside the bucket. When that list reaches 8 entries (and the array has ≥ 64 buckets), it turns into a **red-black tree**, so lookup drops from O(n) to O(log n).
5. On `get`, HashMap finds the bucket by `hashCode`, then finds the key using **`equals`**. That's why the equals/hashCode contract matters.
6. **Load factor 0.75:** when the map is 75% full, the array **doubles** (resize/rehash).
7. On average, `get`/`put` are **O(1)**.
8. Keys should be **immutable**. If you change a field that affects `hashCode` after inserting the key, the entry can no longer be found.

---

## 7. Functional Java: Lambdas and the Stream API

> 📘 **Theory first:** [T8 Programming Paradigms](theory.md#t8-programming-paradigms) — re-read the functional part: pure functions, immutability, declarative style.

### 7.1 Lambda Expressions
A lambda is a short way to implement a **functional interface** (an interface with exactly one abstract method).
```java
// instead of an anonymous class:
Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());

Runnable r = () -> System.out.println("Hi");
Function<Integer, Integer> square = x -> x * x;
Predicate<String> isEmpty = String::isEmpty;   // method reference
```
Key interfaces from `java.util.function`: `Function<T,R>`, `Predicate<T>`, `Consumer<T>`, `Supplier<T>`, `BiFunction<T,U,R>`.

### 7.2 Stream API
A stream is a **pipeline of operations** on data. It doesn't modify the source and it's **lazy**: nothing happens until you call a terminal operation.

```
source → intermediate operations (filter, map, sorted, distinct, limit) → terminal operation (collect, toList, count, forEach, reduce, findFirst, anyMatch)
```

```java
List<String> names = List.of("Alice", "Bob", "Adam", "Charlie");

List<String> result = names.stream()
        .filter(n -> n.startsWith("A"))     // [Alice, Adam]
        .map(String::toUpperCase)           // [ALICE, ADAM]
        .sorted()                           // [ADAM, ALICE]
        .collect(Collectors.toList());      // or .toList() (Java 16+)

int totalLength = names.stream().mapToInt(String::length).sum();

Map<Integer, List<String>> byLength = names.stream()
        .collect(Collectors.groupingBy(String::length));
```

### 7.3 Exercise: Rewrite the Car `get*()` Methods with Streams
Before (loop):
```java
public List<Car> getCarsByBrand(String brand) {
    List<Car> result = new ArrayList<>();
    for (Car car : cars) {
        if (car.getBrand().equals(brand)) result.add(car);
    }
    return result;
}
```
After (stream):
```java
public List<Car> getCarsByBrand(String brand) {
    return cars.stream()
            .filter(car -> car.getBrand().equals(brand))
            .toList();
}

public List<Car> getCarsWithMileageBelow(int max) {
    return cars.stream()
            .filter(car -> car.getMileage() < max)
            .sorted(Comparator.comparingInt(Car::getMileage))
            .toList();
}

public List<String> getAllBrands() {
    return cars.stream()
            .map(Car::getBrand)
            .distinct()
            .toList();
}

public Optional<Car> getCarWithHighestMileage() {
    return cars.stream().max(Comparator.comparingInt(Car::getMileage));
}
```

> 🏋️ **Checkpoint 4 – Collections, Generics, Streams (§6–7):** stop here and do the [Checkpoint 4 tasks](JavaTasks.md#checkpoint-4--collections-generics-streams-67) before you move on.

---

## 8. Exceptions

### 8.1 Hierarchy
```
Throwable
 ├─ Error                    (JVM errors, e.g. OutOfMemoryError – don't catch)
 └─ Exception                (checked: the compiler forces you to handle it)
     ├─ IOException, SQLException ...
     └─ RuntimeException     (unchecked: handling is optional)
         ├─ NullPointerException
         ├─ IllegalArgumentException
         ├─ IllegalStateException
         └─ IndexOutOfBoundsException ...
```

| | Checked | Unchecked |
|---|---|---|
| Extends | `Exception` | `RuntimeException` |
| Compiler forces `try-catch`/`throws` | ✅ | ❌ |
| Typical meaning | external, recoverable situations (file, network) | programmer errors (null, bad argument) |

### 8.2 Throwing (throw / throws)
```java
public void withdraw(BigDecimal amount) {
    if (amount.signum() <= 0) {
        throw new IllegalArgumentException("Amount must be positive");
    }
}

public String readFile(Path path) throws IOException {   // checked, so you declare throws
    return Files.readString(path);
}
```

### 8.3 Catching (try-catch-finally, try-with-resources)
```java
try {
    String content = readFile(Path.of("data.txt"));
} catch (NoSuchFileException e) {          // most specific first
    System.out.println("File not found");
} catch (IOException e) {
    System.out.println("Read error: " + e.getMessage());
} finally {
    System.out.println("ALWAYS runs");
}

// try-with-resources: the resource closes itself (it implements AutoCloseable)
try (BufferedReader br = Files.newBufferedReader(Path.of("data.txt"))) {
    System.out.println(br.readLine());
}
```

### 8.4 A Custom Exception
```java
public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) { super(message); }
}
```
**Good practices:** don't catch bare `Exception` unless you need to, never leave an empty `catch {}`, and pass the cause when wrapping: `throw new MyException("msg", e)`.

---

## 9. Exercise: Your Own ArrayList

Goal: understand how a dynamic array works. Here's a skeleton to finish yourself:
```java
import java.util.Arrays;

public class MyArrayList<T> {
    private static final int DEFAULT_CAPACITY = 10;
    private Object[] elements = new Object[DEFAULT_CAPACITY];
    private int size = 0;

    public void add(T element) {
        if (size == elements.length) grow();
        elements[size++] = element;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) elements[index];
    }

    @SuppressWarnings("unchecked")
    public T remove(int index) {
        checkIndex(index);
        T removed = (T) elements[index];
        System.arraycopy(elements, index + 1, elements, index, size - index - 1);
        elements[--size] = null;            // release the reference for the GC
        return removed;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    private void grow() {
        elements = Arrays.copyOf(elements, elements.length * 2);  // the real ArrayList grows by 1.5x
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
    }
}
```
Add these yourself: `add(int index, T el)`, `set`, `contains`, `indexOf`, `clear`, implement `Iterable<T>` (so for-each works), and **tests** for every method.

> 🏋️ **Checkpoint 5 – Exceptions and Your Own ArrayList (§8–9):** stop here and do the [Checkpoint 5 tasks](JavaTasks.md#checkpoint-5--exceptions-and-your-own-arraylist-89) before you move on.

---

## 10. JSON

> 📘 **Theory first:** [T9 Data Formats and Serialization](theory.md#t9-data-formats-and-serialization) — what serialization is and how JSON, XML and YAML differ.

JSON (JavaScript Object Notation) is a text format for exchanging data, and the standard for REST APIs.
```json
{
  "brand": "Toyota",
  "mileage": 120000,
  "electric": false,
  "tags": ["sedan", "hybrid"],
  "owner": { "name": "Alice" }
}
```

**Serialization** is object → JSON; **deserialization** is JSON → object. In Java the standard library for this is **Jackson** (Spring uses it automatically).

`build.gradle`:
```groovy
implementation 'com.fasterxml.jackson.core:jackson-databind:2.17.2'
```

```java
ObjectMapper mapper = new ObjectMapper();

// object → JSON
String json = mapper.writeValueAsString(new Car("Toyota", 120000));

// JSON → object (the class needs a no-arg constructor + setters, or @JsonCreator; records work out of the box)
Car car = mapper.readValue(json, Car.class);

// list → JSON
String listJson = mapper.writeValueAsString(List.of(car1, car2));

// JSON → list (TypeReference, because generics are erased at runtime)
List<Car> cars = mapper.readValue(listJson, new TypeReference<List<Car>>() {});
```
Useful annotations: `@JsonProperty("name")`, `@JsonIgnore`, `@JsonIgnoreProperties(ignoreUnknown = true)`.

---

## 11. HTTP and REST

> 📘 **Theory first:** [T10 How the Internet Works](theory.md#t10-how-the-internet-works) · [T11 APIs](theory.md#t11-apis) · [T12 Cookies, Sessions, Tokens](theory.md#t12-state-on-the-web-cookies-sessions-tokens) — **what an API is** and how the internet carries requests, before you design endpoints.

### 11.1 What HTTP Is For
HTTP is a **request → response** protocol between a client (browser, app) and a server. It's **stateless**: every request is independent. HTTPS is HTTP encrypted with TLS.

Example request:
```
POST /cars HTTP/1.1
Host: api.example.com
Content-Type: application/json
Authorization: Bearer abc123

{"brand": "Toyota", "mileage": 0}
```
Response:
```
HTTP/1.1 201 Created
Location: /cars/42
Content-Type: application/json

{"id": 42, "brand": "Toyota", "mileage": 0}
```

### 11.2 HTTP Methods

| Method | Used for | Idempotent? | Safe? |
|---|---|:-:|:-:|
| `GET` | read a resource | ✅ | ✅ |
| `POST` | create a resource / trigger an action | ❌ | ❌ |
| `PUT` | **fully** replace a resource | ✅ | ❌ |
| `PATCH` | **partially** update | ❌ (not guaranteed) | ❌ |
| `DELETE` | delete | ✅ | ❌ |

### 11.3 Status Codes
- **2xx (success):** `200 OK`, `201 Created`, `204 No Content`
- **3xx (redirect):** `301 Moved Permanently`, `302 Found`, `304 Not Modified`
- **4xx (client error):** `400 Bad Request`, `401 Unauthorized` (not authenticated), `403 Forbidden` (no permission), `404 Not Found`, `409 Conflict`, `422 Unprocessable Entity`
- **5xx (server error):** `500 Internal Server Error`, `502 Bad Gateway`, `503 Service Unavailable`

### 11.4 HTTP Headers
Metadata of the request/response: `Content-Type`, `Accept`, `Authorization`, `Cookie` / `Set-Cookie`, `Cache-Control`, `Location`, `User-Agent`.

### 11.5 REST Architecture
**REST** is an API design style built around **resources** (nouns) that you act on with HTTP methods.

**URI: path and query**
```
https://api.example.com/cars/42/repairs?status=done&page=2
                       └──── path ─────┘└── query string ──┘
```
- The **path** identifies the resource (`/cars/42`).
- The **query** is for filtering, sorting and pagination (`?brand=toyota&sort=mileage`).

**Use plural nouns for resources:**

| ✅ Good | ❌ Bad |
|---|---|
| `GET /cars` | `GET /getAllCars` |
| `GET /cars/42` | `GET /car?id=42` |
| `POST /cars` | `POST /createCar` |
| `DELETE /cars/42` | `GET /deleteCar/42` |
| `GET /cars/42/repairs` | `GET /repairsForCar/42` |

**Resource representation:** the client doesn't get the object itself, but a **representation** of it (usually JSON). The format is negotiated with the `Accept` / `Content-Type` headers.

**Idempotency:** sending a request **N times** has the same effect on the server as sending it **once**.
- `DELETE /cars/42` ×3: the car is deleted (the 2nd and 3rd calls may return 404, but the server state doesn't change).
- `POST /cars` ×3 creates **3 cars**, so it is not idempotent.
- This matters when **retrying** requests after a network error.

### 11.6 HTTP Exercises
Link from the note: <https://docs.google.com/document/d/1jVWc10_ouny_u8ArmnElAP6feGMwEtzCGeXTxVLLeMQ/edit>

Practice tools: `curl`, Postman, IntelliJ HTTP Client (`.http` files).
```bash
curl -i https://jsonplaceholder.typicode.com/posts/1
curl -i -X POST -H "Content-Type: application/json" -d '{"title":"hi"}' https://jsonplaceholder.typicode.com/posts
```

> 📖 Read at this stage: **Clean Code**, Robert C. Martin.

> 🏋️ **Checkpoint 6 – JSON and HTTP (§10–11):** stop here and do the [Checkpoint 6 tasks](JavaTasks.md#checkpoint-6--json-and-http-1011) before you move on.
>
> 🚗 **Start the Car News Tracker here.** Once Checkpoint 6 is done, you know enough to do **M0 – Feed spike** from [`CAR_NEWS_TRACKER_PLAN.md`](CAR_NEWS_TRACKER_PLAN.md#12-milestones): fetch a real RSS feed with `HttpClient`, parse it, print titles and dates, and see a `304` for yourself. It's plain Java, Gradle and HTTP, with no Spring yet.
> From here, keep the project going alongside the guide. Do each milestone once its checkpoint is done, and read the extra subsections it needs just before you start it:
>
> | After… | Milestone | Read just in time |
> |---|---|---|
> | Checkpoint 6 (§11) | **M0** Feed spike | — |
> | Checkpoint 8 (§15) | **M1** Project skeleton | §16.9 Flyway, §22.2 docker compose, §27.3 GitHub Actions |
> | Checkpoint 9 (§17) | **M2** Fetching and storing | §20.3 Testcontainers, §25.4 Virtual Threads |
> | Checkpoint 10 (§20) | **M3** Tagging and stories, **M4** Reading the news | §24 for `StoryMatcher` |
> | Checkpoint 10 (§20) | **M5** Users and the personal feed | — (§19 Security is already done) |
> | Checkpoint 11 (§22) | **M6** Polish and publish | §27.4 README |
>
> Doing the project while you learn shows you *why* each topic exists, and the capstone at §27 becomes finishing work you've already started, not starting from zero.

---

## 12. Spring

> 📘 **Theory first:** [T13 Frameworks, IoC and DI](theory.md#t13-frameworks-inversion-of-control-and-dependency-injection) — library vs framework, Inversion of Control and proxies; this is what Spring does under the hood.

Generate a starter project at <https://start.spring.io>: Gradle, Java 21, dependencies **Spring Web** and **Spring Data MongoDB**.

### 12.1 The DI Container and Dependency Injection
**Dependency Injection:** a class **doesn't create** its dependencies (`new`); it **receives them from outside**. In Spring, the **container (ApplicationContext)** does this: it creates objects (**beans**), manages them and injects them.

Benefits: loose coupling, easy testing (you pass in a mock), a single instance (singleton) instead of many.

```java
@Service
public class CarService {
    private final CarRepository repository;

    // CONSTRUCTOR injection: recommended (final fields, easy to test)
    // with a single constructor, @Autowired isn't needed
    public CarService(CarRepository repository) {
        this.repository = repository;
    }
}
```
Avoid `@Autowired` on fields (field injection): it makes testing harder and hides dependencies.

### 12.2 Beans and Stereotypes

| Annotation | Layer / role |
|---|---|
| `@Component` | generic bean |
| `@Service` | business logic |
| `@Repository` | data access (+ database exception translation) |
| `@RestController` | REST controller (`@Controller` + `@ResponseBody`, so it returns JSON) |

### 12.3 Configuration Classes
Use them when you want a bean of a class you can't annotate (e.g. from a library):
```java
@Configuration
public class AppConfig {
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper().findAndRegisterModules();
    }

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}
```

### 12.4 REST Controllers
```java
@RestController
@RequestMapping("/cars")                         // prefix for all methods
public class CarController {
    private final CarService service;

    public CarController(CarService service) { this.service = service; }

    @GetMapping                                  // GET /cars?brand=Toyota
    public List<Car> getAll(@RequestParam(required = false) String brand) {
        return service.findAll(brand);
    }

    @GetMapping("/{id}")                         // GET /cars/42
    public Car getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PostMapping                                 // POST /cars + JSON body
    @ResponseStatus(HttpStatus.CREATED)
    public Car create(@RequestBody Car car) {
        return service.save(car);
    }

    @PutMapping("/{id}")
    public Car update(@PathVariable String id, @RequestBody Car car) { ... }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) { service.delete(id); }

    @GetMapping("/me")
    public String info(@RequestHeader("User-Agent") String userAgent,
                       @CookieValue(value = "session", required = false) String session) {
        return userAgent + " / " + session;
    }
}
```

| Annotation | Where the data comes from |
|---|---|
| `@RequestMapping` | maps a URL (and optionally a method) to a class/method |
| `@GetMapping`, `@PostMapping`, … | shortcuts for specific HTTP methods |
| `@PathVariable` | from the **path**: `/cars/{id}` |
| `@RequestParam` | from the **query string**: `?brand=Toyota` |
| `@RequestHeader` | from an HTTP **header** |
| `@CookieValue` | from a **cookie** |
| `@RequestBody` | from the **body** (JSON → object) |

Global error handling:
```java
@RestControllerAdvice
public class ErrorHandler {
    @ExceptionHandler(CarNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handle(CarNotFoundException e) {
        return Map.of("error", e.getMessage());
    }
}
```

### 12.5 Spring Data
You write an **interface** and Spring generates the implementation, even from **method names**:
```java
public interface CarRepository extends MongoRepository<Car, String> {
    List<Car> findByBrand(String brand);
    List<Car> findByMileageLessThan(int mileage);
}
```

---

## 13. MongoDB

> 📘 **Theory first:** [T14 Databases: SQL vs NoSQL](theory.md#t14-databases-sql-vs-nosql) — SQL vs NoSQL and the NoSQL families, so you know why you'd pick MongoDB.

**MongoDB** is a document-oriented NoSQL database: it stores **documents** (JSON-like, technically BSON) in **collections**. There's no rigid schema.

| SQL | MongoDB |
|---|---|
| table | collection |
| row | document |
| column | field |
| JOIN | embedded documents / `$lookup` |

### 13.1 Running a Local Server
The easiest way is Docker:
```bash
docker run -d --name mongo -p 27017:27017 mongo:7
```
Or install on macOS: `brew tap mongodb/brew && brew install mongodb-community && brew services start mongodb-community`.
To browse data: **MongoDB Compass** or `mongosh`.

### 13.2 MongoDB in Spring
`application.properties`:
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/cars_db
```

Document:
```java
@Document(collection = "cars")
public class Car {
    @Id
    private String id;          // Mongo generates an ObjectId
    private String brand;
    private int mileage;
    // constructors, getters
}
```

### 13.3 CRUD
```java
@Service
public class CarService {
    private final CarRepository repository;
    public CarService(CarRepository repository) { this.repository = repository; }

    public Car save(Car car)          { return repository.save(car); }              // Create / Update
    public List<Car> findAll()        { return repository.findAll(); }             // Read
    public Car findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));                   // Read one
    }
    public void delete(String id)     { repository.deleteById(id); }               // Delete
}
```
The same in `mongosh`:
```js
use cars_db
db.cars.insertOne({ brand: "Toyota", mileage: 1000 })
db.cars.find({ brand: "Toyota" })
db.cars.updateOne({ brand: "Toyota" }, { $set: { mileage: 2000 } })
db.cars.deleteOne({ brand: "Toyota" })
```

> 🎯 **Milestone:** at this point (Java + OOP + collections + streams + Spring REST + MongoDB + tests) you can correctly solve a **typical recruitment task**. Build a complete mini-project, e.g. a REST API for managing cars with CRUD, validation, error handling and tests, and put it on GitHub.

> 🏋️ **Checkpoint 7 – Spring and MongoDB (§12–13):** stop here and do the [Checkpoint 7 tasks](JavaTasks.md#checkpoint-7--spring-and-mongodb-1213) before you move on.

---

## 14. Git

> 📘 **Theory first:** [T5 Version Control](theory.md#t5-version-control) — re-read: merge vs rebase, remotes and pull requests.

```bash
git init                         # new repository
git clone <url>                  # clone an existing one

git status                       # what changed
git diff                         # uncommitted changes (diff --staged: changes added to the commit)

git add File.java                # add to the staging area
git add .                        # everything
git commit -m "Add bubble sort with tests"   # save the changes

git push origin main             # send to the server (GitHub)
git pull                         # fetch and merge changes from the server

git branch                       # list branches
git branch feature/cars          # new branch
git checkout feature/cars        # switch to it (modern: git switch feature/cars)
git checkout -b feature/cars     # create and switch (git switch -c feature/cars)

git checkout main
git merge feature/cars           # merge the branch into main

git log --oneline --graph        # history
```
**Merge conflict:** Git marks the file with `<<<<<<<`, `=======`, `>>>>>>>`. Pick the correct version by hand, remove the markers, then `git add` and `git commit`.

**Good practices:** small commits with meaningful messages, a separate branch per feature, a `.gitignore` file (e.g. `build/`, `.idea/`, `out/`, `*.class`).

---

## 15. Testing: Groovy and Spock

> 📘 **Theory first:** [T7 Testing Theory](theory.md#t7-testing-theory) — re-read: test types, the pyramid, BDD.

### 15.1 Why Writing Tests Matters So Much
- Tests catch bugs **before** they reach production.
- They give you **confidence to refactor**: you change code and immediately know if you broke something.
- They are **living documentation** of how the code should behave.
- They push you toward better design: code that's hard to test is usually badly designed.
- In recruitment, a take-home task without tests is a common reason for rejection.

**Test pyramid:** many **unit** tests (fast), fewer **integration** tests (e.g. with a database), fewest **E2E** tests.

### 15.2 Groovy
A JVM language with syntax very close to Java's, but more concise (optional semicolons and types, `def`, closures). In the Java world it's used mainly for tests (Spock) and in older Gradle build files.

### 15.3 Spock
A Groovy testing framework with a readable `given / when / then` structure and excellent parameterized tests.

`build.gradle`:
```groovy
plugins {
    id 'java'
    id 'groovy'
}
dependencies {
    testImplementation 'org.spockframework:spock-core:2.3-groovy-4.0'
}
test { useJUnitPlatform() }
```
Tests go in `src/test/groovy/`:
```groovy
import spock.lang.Specification

class AlgorithmsSpec extends Specification {

    def "should convert #decimal to binary #binary"() {
        expect:
        Algorithms.toBinary(decimal) == binary

        where:
        decimal | binary
        0       | "0"
        5       | "101"
        10      | "1010"
    }

    def "should throw for negative factorial"() {
        when:
        Algorithms.factorial(-1)

        then:
        thrown(IllegalArgumentException)
    }

    def "should save car using repository"() {
        given:
        def repository = Mock(CarRepository)
        def service = new CarService(repository)
        def car = new Car("Toyota", 0)

        when:
        service.save(car)

        then:
        1 * repository.save(car)       // verifies save was called exactly once
    }
}
```

---

> **From here to section 27, the topics are additions.** They aren't in the original note, but almost every junior Java job ad expects them. Learn them after (or alongside) Spring + MongoDB.

> 🏋️ **Checkpoint 8 – Git and Spock (§14–15):** stop here and do the [Checkpoint 8 tasks](JavaTasks.md#checkpoint-8--git-and-spock-1415) before you move on.

---

## 16. SQL and Relational Databases

> 📘 **Theory first:** [T14 Databases: SQL vs NoSQL](theory.md#t14-databases-sql-vs-nosql) — relational model, ACID vs BASE, replication vs sharding.

Most Java backend jobs use a **relational database** (PostgreSQL, MySQL, Oracle) rather than MongoDB. SQL is a must.

### 16.1 Core Concepts
- **Table** = rows + columns with fixed types.
- **Primary key (PK)** = unique identifier of a row.
- **Foreign key (FK)** = a column that points to a PK in another table (a relation).
- **Constraints:** `NOT NULL`, `UNIQUE`, `CHECK`, `DEFAULT`.

Run PostgreSQL locally:
```bash
docker run -d --name postgres -p 5432:5432 -e POSTGRES_USER=cars -e POSTGRES_PASSWORD=secret -e POSTGRES_DB=cars postgres:16
```
Connect with IntelliJ's *Database* tool window, DBeaver, or `psql`.

### 16.2 Creating Tables (DDL)
```sql
CREATE TABLE owners (
    id    BIGSERIAL PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE cars (
    id       BIGSERIAL PRIMARY KEY,
    brand    VARCHAR(50) NOT NULL,
    mileage  INT NOT NULL DEFAULT 0 CHECK (mileage >= 0),
    owner_id BIGINT REFERENCES owners(id)
);
```

### 16.3 CRUD (DML)
```sql
INSERT INTO owners (name, email) VALUES ('Alice', 'alice@example.com');
INSERT INTO cars (brand, mileage, owner_id) VALUES ('Toyota', 12000, 1);

SELECT brand, mileage FROM cars WHERE mileage < 50000 ORDER BY mileage DESC LIMIT 10;

UPDATE cars SET mileage = 13000 WHERE id = 1;

DELETE FROM cars WHERE id = 1;
```
⚠️ `UPDATE` / `DELETE` without `WHERE` changes **every row**.

### 16.4 JOINs
```sql
-- INNER JOIN: only owners who have cars
SELECT o.name, c.brand
FROM owners o
JOIN cars c ON c.owner_id = o.id;

-- LEFT JOIN: all owners, cars or NULL
SELECT o.name, c.brand
FROM owners o
LEFT JOIN cars c ON c.owner_id = o.id;
```

| Join | Returns |
|---|---|
| `INNER JOIN` | only matching rows from both tables |
| `LEFT JOIN` | all rows from the left table + matches (or `NULL`) |
| `RIGHT JOIN` | all rows from the right table + matches (or `NULL`) |
| `FULL JOIN` | all rows from both sides |

### 16.5 Aggregations
```sql
SELECT o.id, o.name, COUNT(c.id) AS car_count, AVG(c.mileage) AS avg_mileage
FROM owners o
LEFT JOIN cars c ON c.owner_id = o.id
GROUP BY o.id, o.name
HAVING COUNT(c.id) > 1;          -- HAVING filters groups, WHERE filters rows
```
Functions: `COUNT`, `SUM`, `AVG`, `MIN`, `MAX`.

### 16.6 Indexes
An index is like a book's index: it makes lookups by a column fast (O(log n) instead of a full scan).
```sql
CREATE INDEX idx_cars_brand ON cars(brand);
```
- PKs and `UNIQUE` columns get an index automatically.
- Index columns you often use in `WHERE`, `JOIN` and `ORDER BY`.
- Cost: every index slows down `INSERT`/`UPDATE` and takes disk space.
- Check how a query runs with `EXPLAIN ANALYZE SELECT ...`.

### 16.7 Transactions and ACID
A **transaction** groups several operations into one: either all succeed or none do.
```sql
BEGIN;
UPDATE accounts SET balance = balance - 100 WHERE id = 1;
UPDATE accounts SET balance = balance + 100 WHERE id = 2;
COMMIT;   -- or ROLLBACK;
```
**ACID:**
- **Atomicity:** all or nothing.
- **Consistency:** the database moves from one valid state to another (constraints hold).
- **Isolation:** concurrent transactions don't see each other's half-finished work.
- **Durability:** once committed, data survives a crash.

**Isolation levels** (weakest → strongest): `READ UNCOMMITTED`, `READ COMMITTED` (PostgreSQL default), `REPEATABLE READ`, `SERIALIZABLE`. They protect against dirty reads, non-repeatable reads and phantom reads.

### 16.8 Normalization (in short)
Don't store the same information in several places. Instead of an `owner_name` column in `cars`, keep owners in their own table and reference them by `owner_id`. Less duplication means fewer inconsistencies.

### 16.9 Schema Migrations: Flyway
In real projects, the schema is changed with **versioned migration scripts**, not by hand.
```
src/main/resources/db/migration/
├── V1__create_owners_and_cars.sql
└── V2__add_index_on_brand.sql
```
Add `implementation 'org.flywaydb:flyway-core'` (plus `org.flywaydb:flyway-database-postgresql` for PostgreSQL), and Spring Boot runs pending migrations on startup. Never edit a migration that has already run; add a new one.

---

## 17. JPA, Hibernate and Spring Data JPA

> 📘 **Theory first:** [T15 ORM](theory.md#t15-orm-object-relational-mapping) — the problem an ORM solves, entity states and dirty checking.

- **ORM (Object-Relational Mapping):** maps Java objects to database tables.
- **JPA (Jakarta Persistence):** the **specification** (annotations + interfaces).
- **Hibernate:** the most popular JPA **implementation**.
- **Spring Data JPA:** repositories on top of JPA (like `MongoRepository`, but for SQL).

`build.gradle`:
```groovy
implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
runtimeOnly 'org.postgresql:postgresql'
```

`application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/cars
    username: cars
    password: secret
  jpa:
    hibernate:
      ddl-auto: validate   # Flyway creates the schema; Hibernate only checks it matches
    open-in-view: false    # recommended: no lazy loading in controllers
    show-sql: true         # handy while learning
```

### 17.1 Entities
```java
@Entity
@Table(name = "cars")
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    private int mileage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private Owner owner;

    @Version
    private Long version;               // optimistic locking (see section 29)

    protected Car() {}                  // JPA requires a no-arg constructor

    public Car(String brand, int mileage) {
        this.brand = brand;
        this.mileage = mileage;
    }
    // getters, setOwner(), business methods...
}

@Entity
@Table(name = "owners")
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Car> cars = new ArrayList<>();

    public void addCar(Car car) {       // keep both sides of the relation in sync
        cars.add(car);
        car.setOwner(this);
    }
}
```
- Records **can't** be entities (entities need to be mutable and have a no-arg constructor), but they're perfect for DTOs.
- With MongoDB the id was a `String`; with JPA it's usually `Long`.

### 17.2 Relationships

| Annotation | Example | Default fetch |
|---|---|---|
| `@OneToOne` | User ↔ Profile | EAGER |
| `@ManyToOne` | many Cars → one Owner | **EAGER** (set it to LAZY!) |
| `@OneToMany` | one Owner → many Cars | LAZY |
| `@ManyToMany` | Students ↔ Courses | LAZY |

- The side with the foreign key (`@ManyToOne` + `@JoinColumn`) is the **owning side**. `mappedBy` marks the other side.
- **LAZY:** related data is loaded only when you access it. **EAGER:** always loaded immediately. Prefer LAZY and load what you need explicitly.
- Accessing a LAZY relation after the transaction has ended throws **`LazyInitializationException`**.

### 17.3 The N+1 Problem (classic interview question)
```java
List<Owner> owners = ownerRepository.findAll();     // 1 query
for (Owner o : owners) {
    o.getCars().size();                             // +1 query PER owner → N extra queries
}
```
With 1,000 owners that's 1,001 queries. Fixes:
```java
@Query("SELECT DISTINCT o FROM Owner o LEFT JOIN FETCH o.cars")
List<Owner> findAllWithCars();                      // 1 query with a JOIN

@EntityGraph(attributePaths = "cars")
List<Owner> findByNameStartingWith(String prefix);  // same idea, declaratively
```
Turn on `show-sql` to spot it.

### 17.4 Spring Data JPA Repositories
```java
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByBrand(String brand);                                // derived query
    List<Car> findByMileageBetween(int min, int max);
    boolean existsByBrandAndOwnerId(String brand, Long ownerId);

    @Query("SELECT c FROM Car c WHERE c.owner.name = :name")            // JPQL (uses entity names, not tables)
    List<Car> findByOwnerName(@Param("name") String name);

    Page<Car> findByBrand(String brand, Pageable pageable);            // pagination
}
```
Pagination from a controller: `GET /cars?page=0&size=20&sort=mileage,desc`
```java
@GetMapping
public Page<CarResponse> getAll(Pageable pageable) {
    return repository.findAll(pageable).map(CarResponse::from);
}
```

### 17.5 @Transactional
```java
@Service
public class TransferService {
    @Transactional
    public void transferCar(Long carId, Long newOwnerId) {
        Car car = carRepository.findById(carId).orElseThrow();
        Owner owner = ownerRepository.findById(newOwnerId).orElseThrow();
        car.setOwner(owner);
        // no save() needed: Hibernate's "dirty checking" writes changes at commit
    }

    @Transactional(readOnly = true)
    public List<Car> findAll() { return carRepository.findAll(); }
}
```
Things to know:
- Put `@Transactional` on **service** methods.
- By default it **rolls back on unchecked exceptions** (`RuntimeException`, `Error`), **not** on checked ones (use `rollbackFor = Exception.class` if needed).
- **Self-invocation pitfall:** calling a `@Transactional` method from another method **in the same class** skips the transaction, because Spring applies it through a proxy that only wraps calls from outside.
- It only works on `public` methods of Spring beans.

### 17.6 Entity Pitfalls
- Don't return entities from controllers. Use DTOs (section 18), or you'll leak fields, trigger lazy loading and hit infinite JSON recursion (`Owner → cars → owner → ...`).
- Be careful with `equals`/`hashCode` on entities: don't base them on a generated `id` that's `null` before saving, and don't include LAZY relations.

> 🏋️ **Checkpoint 9 – SQL and JPA (§16–17):** stop here and do the [Checkpoint 9 tasks](JavaTasks.md#checkpoint-9--sql-and-jpa-1617) before you move on.

---

## 18. Spring Boot in Practice

> 📘 **Theory first:** [T16 Software Architecture](theory.md#t16-software-architecture) · [T17 Environments and Configuration](theory.md#t17-environments-and-configuration) · [T18 Observability](theory.md#t18-observability-logs-metrics-traces) — layers and architecture, environments and config, logs/metrics/health checks.

### 18.1 Project Structure
Group code **by feature** (package-by-feature) rather than by layer:
```
com.example.garage
├── GarageApplication.java
├── car/
│   ├── CarController.java      ← HTTP: receives requests, returns DTOs
│   ├── CarService.java         ← business logic, transactions
│   ├── CarRepository.java      ← database access
│   ├── Car.java                ← entity
│   └── dto/
│       ├── CreateCarRequest.java
│       └── CarResponse.java
├── owner/
└── common/                     ← error handling, configuration
```
Rule: **controller → service → repository**. Controllers have no business logic; repositories have no business logic.

### 18.2 DTOs (Data Transfer Objects)
```java
public record CreateCarRequest(
        @NotBlank @Size(max = 50) String brand,
        @PositiveOrZero int mileage) {}

public record CarResponse(Long id, String brand, int mileage) {
    public static CarResponse from(Car car) {
        return new CarResponse(car.getId(), car.getBrand(), car.getMileage());
    }
}
```
Why DTOs: the API doesn't depend on the database schema, you don't leak internal fields (e.g. a password hash), and each endpoint gets exactly the data and validation it needs. Mapping libraries such as MapStruct exist, but hand-written `from()` methods are fine for small projects.

### 18.3 Validation
`implementation 'org.springframework.boot:spring-boot-starter-validation'`
```java
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public CarResponse create(@Valid @RequestBody CreateCarRequest request) {
    return CarResponse.from(service.create(request));
}
```
Common annotations: `@NotNull`, `@NotBlank`, `@Size`, `@Min`, `@Max`, `@Positive`, `@PositiveOrZero`, `@Email`, `@Pattern`, `@Past`, `@Future`.
Invalid input throws `MethodArgumentNotValidException`, which results in **400 Bad Request**.

### 18.4 Consistent Error Responses
Spring 6 has a standard error format, `ProblemDetail` (RFC 7807):
```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CarNotFoundException.class)
    public ProblemDetail handleNotFound(CarNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException e) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Validation failed");
        problem.setProperty("errors", e.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(FieldError::getField,
                        fe -> String.valueOf(fe.getDefaultMessage()),
                        (first, second) -> first)));
        return problem;
    }
}
```

### 18.5 Configuration and Profiles
```yaml
# application.yml (shared)
garage:
  max-cars-per-owner: 5
---
# application-dev.yml, application-test.yml, application-prod.yml (per environment)
```
```java
@ConfigurationProperties(prefix = "garage")
public record GarageProperties(int maxCarsPerOwner) {}
// enable with @ConfigurationPropertiesScan on the main application class
```
- Activate a profile: `SPRING_PROFILES_ACTIVE=dev` or `--spring.profiles.active=dev`.
- **Never commit secrets.** Pass passwords through environment variables, e.g. `SPRING_DATASOURCE_PASSWORD`.

### 18.6 Logging
```java
private static final Logger log = LoggerFactory.getLogger(CarService.class);

log.info("Created car {} for owner {}", car.getId(), ownerId);   // {} placeholders, no string concatenation
log.warn("Owner {} reached the car limit", ownerId);
log.error("Failed to call payment API", exception);             // pass the exception as the last argument
```
- Levels: `ERROR` > `WARN` > `INFO` > `DEBUG` > `TRACE`. Set them in config: `logging.level.com.example=DEBUG`.
- Use a logger instead of `System.out.println`, and never log passwords, tokens or personal data.

### 18.7 API Documentation: OpenAPI / Swagger
```groovy
implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.6.0'
```
Start the app and open `http://localhost:8080/swagger-ui.html`. You get interactive documentation of every endpoint, which is great for a portfolio project.

### 18.8 Actuator
`implementation 'org.springframework.boot:spring-boot-starter-actuator'` adds `/actuator/health`, `/actuator/info` and metrics, which are used for monitoring in production.

### 18.9 Lombok (you'll see it everywhere)
Lombok generates boilerplate at compile time: `@Getter`, `@Setter`, `@RequiredArgsConstructor` (constructor injection), `@Builder`, `@Slf4j` (logger). Many companies use it, so learn to read it. Records cover many of the same use cases in modern Java.

---

## 19. Spring Security Basics

> 📘 **Theory first:** [T19 Security Fundamentals](theory.md#t19-security-fundamentals) · [T12 Cookies, Sessions, Tokens](theory.md#t12-state-on-the-web-cookies-sessions-tokens) — authentication vs authorization, hashing vs encryption, OWASP Top 10, sessions vs tokens.

- **Authentication:** *who are you?* (login). Failing it gives **401 Unauthorized**.
- **Authorization:** *what are you allowed to do?* (roles, permissions). Failing it gives **403 Forbidden**.

`implementation 'org.springframework.boot:spring-boot-starter-security'`. After adding it, **every endpoint requires login by default**.

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())   // OK only for stateless REST APIs that don't use cookies for auth
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/cars/**").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated())
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```

**Key rules:**
- **Never store passwords in plain text.** Store a **hash** (BCrypt), which is slow by design and salted.
- **Session vs token (JWT):**
  - *Session:* the server stores the session and the client holds a cookie with its ID. Simple; logging out is easy.
  - *JWT:* a signed token holds the user's data, and the server stores nothing (stateless). It scales easily, but is hard to revoke before it expires, so keep it short-lived and pair it with a refresh token.
- **CORS:** the browser blocks requests from another origin (e.g. a React app on `localhost:3000` calling `localhost:8080`) unless the server allows it.
- **CSRF:** an attack that abuses the browser automatically sending cookies. It matters when you authenticate with cookies.
- Never trust input from the client: validate it on the server, and use parameterized queries (JPA does this) to prevent **SQL injection**.

---

## 20. Mockito and Integration Tests

> 📘 **Theory first:** [T7 Testing Theory](theory.md#t7-testing-theory) — re-read the test doubles part (stub, fake, mock, spy).

In most companies, **JUnit + Mockito + AssertJ** is the standard (Spock is less common). All of them come with `spring-boot-starter-test`, which picks the JUnit version for you: **JUnit 6 in Spring Boot 4**, JUnit 5 in Spring Boot 3. Don't add your own JUnit version to a Spring Boot project.

### 20.1 Unit Tests with Mockito
A **mock** is a fake object whose behavior you define, so you test one class in isolation.
```java
@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    CarRepository repository;

    @InjectMocks
    CarService service;

    @Test
    void shouldThrowWhenCarNotFound() {
        when(repository.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(42L))
                .isInstanceOf(CarNotFoundException.class);
    }

    @Test
    void shouldSaveCar() {
        CreateCarRequest request = new CreateCarRequest("Toyota", 0);
        when(repository.save(any(Car.class))).thenAnswer(inv -> inv.getArgument(0));

        Car saved = service.create(request);

        assertThat(saved.getBrand()).isEqualTo("Toyota");
        verify(repository).save(any(Car.class));        // was save() called?
        verifyNoMoreInteractions(repository);
    }
}
```
- `when(...).thenReturn(...)` / `thenThrow(...)`: define behavior.
- `verify(mock).method(...)`: check that a call happened (`times(2)`, `never()`).
- `ArgumentCaptor`: capture the argument a mock received and inspect it.
- **Mock vs spy:** a mock is entirely fake; a spy wraps a real object and only overrides what you stub.
- Mock **dependencies** (repositories, external clients), not the class under test. Don't mock simple value objects.

**AssertJ** gives readable assertions: `assertThat(list).hasSize(2).contains("a")`, `assertThat(text).startsWith("Hi")`.

### 20.2 Controller Tests (MockMvc)
```java
@WebMvcTest(CarController.class)              // starts only the web layer
class CarControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean                               // Spring Boot 3.4+; older versions: @MockBean
    CarService service;

    @Test
    void shouldReturnCar() throws Exception {
        when(service.findById(1L)).thenReturn(new Car("Toyota", 0));

        mockMvc.perform(get("/cars/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.brand").value("Toyota"));
    }

    @Test
    void shouldRejectInvalidCar() throws Exception {
        mockMvc.perform(post("/cars")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"brand": "", "mileage": -5}
                                """))
                .andExpect(status().isBadRequest());
    }
}
```

### 20.3 Integration Tests with Testcontainers
Tests against a **real PostgreSQL** in Docker, started automatically:
```groovy
testImplementation 'org.springframework.boot:spring-boot-testcontainers'
testImplementation 'org.testcontainers:junit-jupiter'
testImplementation 'org.testcontainers:postgresql'
```
```java
@SpringBootTest
@Testcontainers
class CarRepositoryIntegrationTest {

    @Container
    @ServiceConnection                          // Spring Boot wires the datasource automatically
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");

    @Autowired
    CarRepository repository;

    @Test
    void shouldSaveAndFindCarByBrand() {
        repository.save(new Car("Toyota", 100));

        assertThat(repository.findByBrand("Toyota")).hasSize(1);
    }
}
```
- `@DataJpaTest`: only the JPA layer (faster).
- `@SpringBootTest`: the whole application context.

### 20.4 TDD (Test-Driven Development)
1. **Red:** write a failing test for the next small piece of behavior.
2. **Green:** write the simplest code that makes it pass.
3. **Refactor:** clean up while the tests stay green.

Try it on the exercises from section 4. The *TDD traps* talk in the resources section covers the common mistakes.

> 🏋️ **Checkpoint 10 – Spring Boot, Security, Testing (§18–20):** stop here and do the [Checkpoint 10 tasks](JavaTasks.md#checkpoint-10--spring-boot-security-testing-1820) before you move on.

---

## 21. Maven

> 📘 **Theory first:** [T6 Build Tools and Dependencies](theory.md#t6-build-tools-and-dependencies) — re-read: dependencies, scopes, artifacts.

Many companies use **Maven** instead of Gradle, so you should be able to read a `pom.xml`.
```xml
<project>
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>garage</artifactId>
    <version>0.0.1-SNAPSHOT</version>

    <properties>
        <java.version>21</java.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>6.1.3</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

| Maven | Gradle | Meaning |
|---|---|---|
| `mvn compile` | `./gradlew compileJava` | compile |
| `mvn test` | `./gradlew test` | run tests |
| `mvn package` | `./gradlew build` | build the JAR |
| `mvn clean install` | `./gradlew clean build publishToMavenLocal` | full build, install into the local repository |
| `<scope>test</scope>` | `testImplementation` | dependency only for tests |
| `pom.xml` (XML) | `build.gradle` (Groovy/Kotlin) | build file |

**Lifecycle:** `validate → compile → test → package → verify → install → deploy`. Running a phase runs all the earlier ones.

Use the wrapper (`./mvnw`, `./gradlew`) so everyone uses the same build tool version.

---

## 22. Docker and Docker Compose

> 📘 **Theory first:** [T20 Containers and Virtualization](theory.md#t20-containers-and-virtualization) — VM vs container, image vs container, volumes, what Kubernetes is.

- **Image:** a read-only template (your app + Java + OS layers).
- **Container:** a running instance of an image.
- **Dockerfile:** the recipe for building an image.
- **Docker Compose:** runs several containers together (app + database).

### 22.1 Dockerfile for Spring Boot (multi-stage)
```dockerfile
# stage 1: build
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN ./gradlew bootJar --no-daemon

# stage 2: run (smaller image, only the JRE)
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### 22.2 docker-compose.yml: App + PostgreSQL
```yaml
services:
  db:
    image: postgres:16
    environment:
      POSTGRES_DB: cars
      POSTGRES_USER: cars
      POSTGRES_PASSWORD: secret
    ports:
      - "5432:5432"
    volumes:
      - db-data:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U cars"]
      interval: 5s
      retries: 10

  app:
    build: .
    depends_on:
      db:
        condition: service_healthy     # wait until the database is actually ready
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://db:5432/cars   # "db" = the service name
      SPRING_DATASOURCE_USERNAME: cars
      SPRING_DATASOURCE_PASSWORD: secret
    ports:
      - "8080:8080"

volumes:
  db-data:
```

### 22.3 Commands
```bash
docker build -t garage .              # build an image
docker run -p 8080:8080 garage        # run a container
docker ps                             # running containers
docker logs -f <container>            # follow logs
docker exec -it <container> bash      # shell inside a container
docker compose up -d --build          # start everything in the background
docker compose down                   # stop (add -v to delete volumes = data)
```
A project that starts with a single `docker compose up` makes a great impression on recruiters.

> 🏋️ **Checkpoint 11 – Maven and Docker (§21–22):** stop here and do the [Checkpoint 11 tasks](JavaTasks.md#checkpoint-11--maven-and-docker-2122) before you move on.

---

## 23. Clean Code, SOLID and Design Patterns

> 📘 **Theory first:** [T16 Software Architecture](theory.md#t16-software-architecture) — coupling and cohesion, separation of concerns.

### 23.1 Clean Code Rules of Thumb
- **Names reveal intent:** `activeCustomers`, not `list2`. Methods are verbs: `calculateTotal()`.
- **Small functions** that do one thing.
- **No magic numbers:** `MAX_LOGIN_ATTEMPTS = 3` instead of a bare `3`.
- **DRY** (Don't Repeat Yourself), **KISS** (Keep It Simple), **YAGNI** (You Aren't Gonna Need It).
- Comments explain *why*, not *what*. If code needs a comment to explain *what* it does, rename or extract.
- Prefer **immutability**: `final` fields, records, `List.of(...)`.
- Return empty collections instead of `null`.

### 23.2 SOLID

| Principle | Meaning | Violation example |
|---|---|---|
| **S**ingle Responsibility | a class has one reason to change | `CarService` that also sends emails and generates PDFs |
| **O**pen/Closed | open for extension, closed for modification | a giant `if/else` on payment type that grows with every new type |
| **L**iskov Substitution | a subclass must work wherever its base class works | `Square extends Rectangle` breaking `setWidth`/`setHeight` |
| **I**nterface Segregation | many small interfaces instead of one fat one | a `Worker` interface forcing robots to implement `eat()` |
| **D**ependency Inversion | depend on abstractions, not concrete classes | `new MySqlRepository()` inside a service instead of injecting an interface |

### 23.3 Design Patterns Worth Knowing

| Pattern | Idea | Where you'll see it |
|---|---|---|
| **Builder** | build complex objects step by step | `HttpRequest.newBuilder()`, Lombok `@Builder` |
| **Factory** | a method decides which object to create | `List.of()`, `LocalDate.of()` |
| **Strategy** | swap algorithms behind one interface | discount rules, payment methods |
| **Singleton** | one instance | Spring beans (singleton by default) |
| **Adapter** | translate one interface to another | wrapping an external API client |
| **Observer** | notify subscribers about events | Spring `ApplicationEvent`, UI listeners |
| **Template Method** | base class defines the steps, subclasses fill them in | `JdbcTemplate`, abstract test classes |
| **Proxy** | a stand-in that adds behavior | Spring `@Transactional`, lazy loading in Hibernate |

**Strategy example** (also shows Open/Closed):
```java
public interface DiscountPolicy {
    BigDecimal apply(BigDecimal price);
}

public class NoDiscount implements DiscountPolicy {
    public BigDecimal apply(BigDecimal price) { return price; }
}

public class PercentageDiscount implements DiscountPolicy {
    private final BigDecimal percent;
    public PercentageDiscount(BigDecimal percent) { this.percent = percent; }
    public BigDecimal apply(BigDecimal price) {
        return price.subtract(price.multiply(percent).divide(BigDecimal.valueOf(100)));
    }
}

// adding a new discount = a new class, no changes to existing code
public BigDecimal checkout(BigDecimal price, DiscountPolicy policy) {
    return policy.apply(price);
}
```

---

## 24. Algorithms, Data Structures and Big-O

Interviews often include a short live-coding task. You don't need competitive programming, but you do need the basics.

### 24.1 Big-O Notation
How running time grows with input size `n`:

| Complexity | Name | Example |
|---|---|---|
| O(1) | constant | `array[i]`, `HashMap.get` |
| O(log n) | logarithmic | binary search, `TreeMap.get` |
| O(n) | linear | loop over a list, `ArrayList.contains` |
| O(n log n) | linearithmic | good sorting (`Collections.sort`, `Arrays.sort`) |
| O(n²) | quadratic | nested loops, bubble sort |
| O(2ⁿ) | exponential | naive recursive Fibonacci |

Also think about **memory** (space complexity).

### 24.2 Data Structures

| Structure | Java | Use it for |
|---|---|---|
| Array / dynamic array | `int[]`, `ArrayList` | indexed access |
| Hash table | `HashMap`, `HashSet` | fast lookup, counting, deduplication |
| Stack (LIFO) | `ArrayDeque` (`push`, `pop`) | undo, bracket matching, DFS |
| Queue (FIFO) | `ArrayDeque` (`offer`, `poll`) | task queues, BFS |
| Priority queue (heap) | `PriorityQueue` | "top K", scheduling |
| Sorted tree | `TreeMap`, `TreeSet` | sorted data, range queries |
| Graph | `Map<Node, List<Node>>` | relationships, routes; BFS / DFS |

### 24.3 Must-Know Techniques
**Binary search** (on a sorted array, O(log n)):
```java
public static int binarySearch(int[] sorted, int target) {
    int low = 0, high = sorted.length - 1;
    while (low <= high) {
        int mid = low + (high - low) / 2;       // avoids int overflow of (low + high)
        if (sorted[mid] == target) return mid;
        if (sorted[mid] < target) low = mid + 1;
        else high = mid - 1;
    }
    return -1;
}
```

**HashMap to trade memory for speed** (two-sum in O(n) instead of O(n²)):
```java
public static int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();   // value → index
    for (int i = 0; i < nums.length; i++) {
        Integer j = seen.get(target - nums[i]);
        if (j != null) return new int[]{j, i};
        seen.put(nums[i], i);
    }
    return new int[0];
}
```

**Counting with a map:**
```java
Map<String, Long> wordCounts = Arrays.stream(text.split("\\s+"))
        .collect(Collectors.groupingBy(String::toLowerCase, Collectors.counting()));
```

Other techniques: **two pointers** (the palindrome check in section 4), **sliding window**, **recursion** (watch out for `StackOverflowError`), **BFS/DFS** on trees and graphs.

**Practice:** solve about 50 *easy* and some *medium* problems on LeetCode or HackerRank. Say your reasoning out loud, as you would in an interview.

> 🏋️ **Checkpoint 12 – Clean Code and Algorithms (§23–24):** stop here and do the [Checkpoint 12 tasks](JavaTasks.md#checkpoint-12--clean-code-and-algorithms-2324) before you move on.

---

## 25. Concurrency Basics

> 📘 **Theory first:** [T21 Concurrency Theory](theory.md#t21-concurrency-theory) — process vs thread, CPU-bound vs I/O-bound, race conditions and deadlocks in theory.

- **Process:** a running program with its own memory.
- **Thread:** a unit of execution inside a process. Threads **share memory**, which is where the problems start.

### 25.1 Race Condition
```java
class Counter {
    private int count = 0;
    void increment() { count++; }      // read → add → write: NOT atomic
}
// two threads calling increment() 10,000 times each → result is often < 20,000
```
Fixes:
```java
synchronized void increment() { count++; }          // only one thread at a time

private final AtomicInteger count = new AtomicInteger();
void increment() { count.incrementAndGet(); }        // lock-free atomic operation
```

### 25.2 ExecutorService
```java
try (ExecutorService executor = Executors.newFixedThreadPool(4)) {   // Java 19+: try-with-resources
    List<Future<Integer>> futures = new ArrayList<>();
    for (int i = 1; i <= 10; i++) {
        int n = i;
        futures.add(executor.submit(() -> n * n));
    }
    for (Future<Integer> f : futures) {
        System.out.println(f.get());                // blocks until the result is ready
    }
}
```

### 25.3 CompletableFuture
```java
CompletableFuture<User> user = CompletableFuture.supplyAsync(() -> userClient.fetch(id));
CompletableFuture<List<Order>> orders = CompletableFuture.supplyAsync(() -> orderClient.fetch(id));

UserProfile profile = user
        .thenCombine(orders, UserProfile::new)       // both calls run in parallel
        .join();
```

### 25.4 Virtual Threads (Java 21)
Very lightweight threads managed by the JVM. You can have millions of them, which is ideal for I/O (HTTP calls, database).
```java
try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> callSlowApi());
}
```
In Spring Boot 3.2+: `spring.threads.virtual.enabled=true`.

### 25.5 Things to Know
- **Thread-safe collections:** `ConcurrentHashMap`, `CopyOnWriteArrayList`. Plain `HashMap` is not thread-safe.
- **Deadlock:** two threads each hold a lock the other needs, so both wait forever. Avoid it by always acquiring locks in the same order.
- `volatile` gives visibility, not atomicity (see section 29).
- **Spring beans are singletons shared by all requests,** so keep services **stateless**: no mutable fields holding per-request data.
- Immutable objects are automatically thread-safe.

---

## 26. Modern Java Features and Optional

### 26.1 Optional
`Optional<T>` makes "there may be no value" explicit instead of returning `null`.
```java
Optional<Car> car = repository.findById(id);

String brand = car.map(Car::getBrand).orElse("unknown");
Car found = car.orElseThrow(() -> new CarNotFoundException(id));
car.ifPresent(c -> log.info("Found {}", c.getBrand()));
```
- ✅ Use it as a **return type** for "might not exist".
- ❌ Don't use it for fields or method parameters.
- ❌ Don't call `get()` without checking. Use `orElse`, `orElseThrow` or `map`.
- ❌ Don't wrap collections; return an empty list instead.

### 26.2 Features by Version (worth knowing up to Java 21)

| Feature | Version | Example |
|---|---|---|
| Lambdas, streams, `Optional` | 8 | covered in section 7 |
| `var` | 10 | `var cars = new ArrayList<Car>();` |
| switch expressions | 14 | covered in section 3.7 |
| text blocks | 15 | `"""` multi-line strings `"""` |
| records | 16 | `record Point(int x, int y) {}` |
| pattern matching `instanceof` | 16 | `if (obj instanceof String s) s.length();` |
| `Stream.toList()` | 16 | `stream.toList()` |
| sealed classes | 17 | `sealed interface Shape permits Circle, Square {}` |
| pattern matching in `switch`, record patterns | 21 | see below |
| sequenced collections | 21 | `list.getFirst()`, `list.getLast()`, `list.reversed()` |
| virtual threads | 21 | section 25.4 |

```java
sealed interface Shape permits Circle, Square {}
record Circle(double radius) implements Shape {}
record Square(double side) implements Shape {}

static double area(Shape shape) {
    return switch (shape) {                      // the compiler checks every case is handled
        case Circle c -> Math.PI * c.radius() * c.radius();
        case Square s -> s.side() * s.side();
    };
}

String json = """
        {
          "brand": "Toyota",
          "mileage": 1000
        }
        """;
```

> 🏋️ **Checkpoint 13 – Concurrency and Modern Java (§25–26):** stop here and do the [Checkpoint 13 tasks](JavaTasks.md#checkpoint-13--concurrency-and-modern-java-2526) before you move on.

---

## 27. Working Like a Professional

> 📘 **Theory first:** [T22 CI/CD](theory.md#t22-cicd) · [T23 How Software Teams Work](theory.md#t23-how-software-teams-work) — **what CI/CD is**, deployment strategies, Scrum and user stories.

### 27.1 IntelliJ Debugger and Shortcuts (macOS)
- **Debugger:** set a breakpoint (click the line gutter), run in Debug mode, then *Step Over* (F8), *Step Into* (F7), *Resume* (⌘⌥R), *Evaluate Expression* (⌥F8). Right-click a breakpoint to add a condition.
- **Shortcuts:** *Search Everywhere* (⇧⇧), *Quick fix* (⌥↩), *Reformat* (⌘⌥L), *Rename* (⇧F6), *Go to declaration* (⌘B), *Extract method* (⌘⌥M), *Generate* (⌘N), *Run tests* (⌃⇧R).

### 27.2 Git in a Team
- Work on a **feature branch**, open a **Pull Request**, get a **code review**, then merge.
- Write clear commit messages: `Add validation for car mileage` (imperative mood).
- Learn `git rebase`, `git stash`, `git cherry-pick` and how to resolve conflicts.
- Receiving review comments is normal. They're about the code, not about you.

### 27.3 CI: GitHub Actions
Automatically run tests on every push. Put this in `.github/workflows/ci.yml`:
```yaml
name: CI
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 21
      - uses: gradle/actions/setup-gradle@v4
      - run: ./gradlew build
```
A green CI badge in your README shows recruiters that your tests actually pass.

### 27.4 A Good README for a Portfolio Project
1. What the project does (1–2 sentences + a screenshot or an example request).
2. Tech stack.
3. How to run it (ideally `docker compose up`).
4. API overview (or a link to Swagger UI).
5. Architecture decisions and what you'd improve next.

### 27.5 How Teams Work (Agile / Scrum)
- Work is split into **tickets** (Jira, GitHub Issues), planned in **sprints** (usually 2 weeks).
- **Daily stand-up:** what I did, what I'll do, what's blocking me.
- **Definition of Done:** code + tests + review + merged (+ deployed).
- As a junior: **ask questions** after you've tried for a reasonable time (say, 30–60 minutes), and say what you've already tried.

### 27.6 AI Tools
AI assistants are part of daily work now, but in interviews and on the job you must **understand and be able to explain every line you commit**. Use them to learn and speed up, not to skip understanding.

> 🏆 **Final Boss – Capstone:** you now know everything the capstone needs (CI and a good README included). Stop here and finish the Car News Tracker until it ticks every box on the [Final Boss checklist](JavaTasks.md#final-boss--capstone) before you move on.

---

## 28. What's Next?

> 📘 **Theory first:** [T24 Scalability and Distributed Systems](theory.md#t24-scalability-and-distributed-systems) · [T25 Cloud Basics](theory.md#t25-cloud-basics) · [T26 Frontend, Backend and Fullstack](theory.md#t26-frontend-backend-and-fullstack) — scaling, caching and queues, cloud basics, frontend vs backend. Read before designing the NBA project.

| Topic | What it's about |
|---|---|
| **JVM** | how it works: class loading, bytecode, JIT, memory areas (heap, stack, metaspace) |
| **Garbage Collector** | automatic memory reclamation; generations (young/old); algorithms G1 (default), ZGC, Parallel |
| **Servers** | Tomcat (Spring Boot default, thread-per-request model), Undertow, Netty (non-blocking, event loop, e.g. Spring WebFlux) |
| **Advanced Gradle** | multi-module builds, custom tasks, version catalogs (`libs.versions.toml`) |
| **Frontend** | HTML + CSS + JavaScript + a framework (React / Angular / Vue) |
| **Linux / Bash** | `ls, cd, grep, find, cat, less, tail -f, ps, kill, chmod, ssh, curl`, pipes `\|` |
| **Regex** | text patterns, e.g. `^[A-Z][a-z]+$`, `\\d{2}-\\d{3}`; in Java `Pattern`/`Matcher`, `String.matches` |
| **Effective Java** | read it **after a few months of commercial work**, when everything will "click" |

SQL, JPA, Docker, concurrency and the other junior essentials are covered in sections 16–27. Beyond them: **Kafka/RabbitMQ** (messaging), **Redis** (caching), **microservices**, **cloud basics** (AWS/Azure/GCP) and **Kubernetes**. These usually come after your first job.

---

## 29. Interview Questions with Answers

> 📘 **Theory first:** [T27 Soft Skills](theory.md#t27-soft-skills) — soft skills and STAR answers. Then answer every ★ self-check in theory.md out loud.

### 29.1 Frontend

**Class component vs function component (React)?**
A class component is a class extending `React.Component`, with state in `this.state` and lifecycle methods (`componentDidMount`…). A function component is a plain function returning JSX; it handles state and effects with **hooks** (`useState`, `useEffect`). Function components are the standard today: less code, no `this` problems, and logic is easier to share (custom hooks).

**What is an arrow function?**
A shorter function syntax: `const add = (a, b) => a + b;`. The key difference: it **has no own `this`**; it takes `this` from the surrounding context (lexically). It also has no `arguments` and can't be used with `new`.

**How would you store a session so the user is still logged in after closing and reopening the browser?**
In a **persistent cookie** (with `Expires`/`Max-Age` set; a session cookie without them disappears when the browser closes) holding a session ID or a **refresh token**. On the next visit the server reads the cookie and renews the session. `localStorage` with a token is an alternative, but less secure (readable by JS, so vulnerable to XSS).

**Which two key security flags should a session cookie have? What do `HttpOnly` and `Secure` do?**
- **`HttpOnly`:** the cookie is **not accessible to JavaScript** (`document.cookie`), which protects against session theft via XSS.
- **`Secure`:** the cookie is sent **only over HTTPS**, so it can't leak over an unencrypted connection.
- Bonus: **`SameSite=Lax/Strict`** protects against CSRF.

**Favorite ES6 features: object destructuring and the spread operator.**
```js
const { name, age } = user;          // object destructuring
const [first, ...rest] = [1, 2, 3];  // array destructuring + rest
const merged = { ...defaults, ...options };  // object spread
```
Other ES6 features: `let`/`const`, arrow functions, template literals, classes, `import`/`export` modules, Promises.

**`var list = [1, 2, 3]; var other = [0, ...list];` – is `list` mutated?**
**No.** Spread creates a **new array** `other = [0, 1, 2, 3]`, and `list` stays `[1, 2, 3]`. Note: it's a **shallow copy**, so objects inside are shared.

**Do microservices exist in the frontend world?**
Yes, as **micro frontends**: an application made of independently built and deployed parts (e.g. Module Federation, single-spa).
- ✅ Independent teams and deployments, possible to mix technologies, easier to scale the organization.
- ❌ More complexity, risk of inconsistent UI, duplicated dependencies (bigger bundles), harder communication between parts and harder E2E testing.

**What does `console.log(a); let a = "hello";` print, and why?**
**`ReferenceError: Cannot access 'a' before initialization`**. The `let` declaration is hoisted, but the variable sits in the **Temporal Dead Zone** until its declaration line. (With `var` it would print `undefined`.)

**`var` vs `let` vs `const`?**

| | `var` | `let` | `const` |
|---|---|---|---|
| Scope | function | block | block |
| Hoisting | yes, initialized to `undefined` | yes, but TDZ | yes, but TDZ |
| Reassignment | ✅ | ✅ | ❌ |
| Redeclaration | ✅ | ❌ | ❌ |

`const` doesn't mean immutable: `const arr = []; arr.push(1)` works.

**What is hoisting?**
The mechanism where declarations (`var`, functions, `let`/`const`, classes) are "moved" to the top of their scope before the code runs. Function declarations are hoisted completely (you can call them before their definition), `var` gets `undefined`, and `let`/`const` go into the TDZ.

**What is Redux?**
A library for **managing global application state**. There's a single **store**; state changes only through **actions** (`dispatch`), and the new state is computed by pure **reducer** functions. It gives predictability and easy debugging (Redux DevTools). Today it's written with **Redux Toolkit**.

**How do you attach a click handler to a button in plain JS?**
```js
const btn = document.querySelector('#myButton');
btn.addEventListener('click', (event) => {
    console.log('Clicked!');
});
```

**What do you like most about TypeScript?**
Sample answer: static typing catches errors at compile time instead of in front of users; great IDE hints and safe refactoring; types act as documentation; union types, generics, strict null checks.

**How does TypeScript code end up running as JavaScript?**
TS is **transpiled** (by `tsc`, esbuild, SWC or Babel) into plain JavaScript. Types are **removed** (type erasure), because they only exist at compile time. Browsers and Node run plain JS.

**What does migrating a project from JS to TS look like in practice?**
Gradually: add a `tsconfig.json` with `allowJs: true`, rename `.js` files to `.ts` one at a time (starting from the "leaves", e.g. utils), install library types (`@types/...`), tolerate `any` at first, then turn on stricter rules (`strict`, `noImplicitAny`).

**What approaches to writing CSS do you know?**
- **BEM:** naming convention `block__element--modifier`, e.g. `card__title--active`.
- **CSS Modules:** class names scoped to a component, no naming conflicts.
- **CSS-in-JS:** styles in JS (styled-components, Emotion).
- **Utility-first:** Tailwind CSS.
- **Preprocessors:** SASS/SCSS.

**What is Babel for?**
It's a **JavaScript transpiler**: it turns modern JS (ES6+), JSX and TypeScript into code older browsers understand. With polyfills (core-js) it adds missing features.

### 29.2 Backend

**LinkedList vs ArrayList?**
See [6.3](#63-list-arraylist-vs-linkedlist). `ArrayList` is a dynamic array: fast `get(i)` in O(1), low memory overhead, CPU-cache friendly. `LinkedList` is a doubly linked list: fast insert/remove at the ends, slow index access O(n), high memory overhead. In practice, almost always `ArrayList`.

**What is the `volatile` keyword for?**
It guarantees **visibility** of a variable's changes across threads: writes go to main memory and reads always see the latest value (a *happens-before* relationship), and it prevents instruction reordering. It does **not provide atomicity**: `count++` on a `volatile int` is still unsafe. Use `AtomicInteger` or `synchronized` for that. Typical use: a `volatile boolean running` flag.

**What ways do you know to parallelize work in Java?**
- `Thread` / `Runnable` (low level),
- **`ExecutorService`** (thread pools, `Executors.newFixedThreadPool(n)`), `Future`,
- **`CompletableFuture`**: asynchronous chains (`supplyAsync`, `thenApply`, `allOf`),
- **ForkJoinPool** (divide and conquer),
- **parallel streams**: `list.parallelStream()`,
- **virtual threads** (Java 21): `Executors.newVirtualThreadPerTaskExecutor()`, ideal for I/O-bound work,
- synchronization: `synchronized`, `ReentrantLock`, `Atomic*`, `ConcurrentHashMap`, `CountDownLatch`.

**What tasks have you solved with multithreading, and how?**
Prepare your own example, e.g.: "Calling several external APIs in parallel with `CompletableFuture.allOf(...)`, which cut response time from the sum of the calls to the slowest one" or "Processing a large file in batches with a fixed-size `ExecutorService`".

**Optimistic vs pessimistic locking (`@Version` in JPA)?**
- **Pessimistic:** you lock the record **before** editing (`SELECT ... FOR UPDATE`, `@Lock(PESSIMISTIC_WRITE)`). Others wait. Safe, but slower and can cause deadlocks. Good when conflicts are frequent.
- **Optimistic:** no locking; you assume conflicts are rare. The entity has a version field:
  ```java
  @Version
  private Long version;
  ```
  On save: `UPDATE ... SET ..., version = version + 1 WHERE id = ? AND version = ?`. If someone changed the record in the meantime, 0 rows are updated and an **`OptimisticLockException`** is thrown. Efficient when conflicts are rare.

**Two users edit the same description and press "save" almost at the same time. How do you design it so they don't overwrite each other and the second one sees an error?**
**Optimistic locking:**
1. When reading, the client gets the description **with a version number** (or an `ETag` header).
2. When saving, it sends that version back (in the body or via `If-Match`).
3. The server runs `UPDATE ... WHERE id = ? AND version = ?` and increments the version.
4. The first save succeeds (version 1 → 2). The second still has version 1, so 0 rows change, an exception is thrown and the response is **`409 Conflict`** (or `412 Precondition Failed` with `If-Match`). The UI shows: "Someone changed this description in the meantime, refresh and try again."

It works the same way in MongoDB: Spring Data supports `@Version` on documents.

**Main differences between MongoDB and Cassandra?**

| | MongoDB | Cassandra |
|---|---|---|
| Model | document (JSON/BSON) | wide-column |
| Architecture | primary–secondary (replica set), one node accepts writes | peer-to-peer, **no master**, every node accepts writes |
| Strength | flexible queries, indexes, aggregations | **huge write throughput**, linear scalability, high availability |
| Consistency | strong by default (reads from primary) | **tunable** (consistency level: ONE, QUORUM, ALL), usually eventual |
| Queries | rich, ad hoc | CQL; you design tables **around your queries**, limited filtering |
| Typical use | CRUD apps, catalogs, CMS | logs, IoT, time series, multi-datacenter data |

**Stream API: return the list of values for keys starting with "a".**
```java
Map<String, Integer> map = new HashMap<>();
map.put("Angel", 1);
map.put("analfabeta", 2);
map.put("Bar", 3);

List<Integer> result = map.entrySet().stream()
        .filter(e -> e.getKey().toLowerCase().startsWith("a"))  // "Angel" has a capital A!
        .map(Map.Entry::getValue)
        .sorted()                 // HashMap doesn't guarantee order
        .toList();
// [1, 2]
```
Traps the interviewer is waiting for: (1) without `toLowerCase()`, "Angel" gets filtered out; (2) `HashMap` has no order, so without `sorted()` the result could be `[2, 1]`.

### 29.3 Questions on the Added Topics

**Why is `String` immutable, and what's the String pool?**
String literals are stored in a shared **pool** and reused, which is only safe if strings can't change. Immutability also makes strings thread-safe, safe as `HashMap` keys (the hash never changes) and safe for security-sensitive values (file paths, URLs).

**`==` vs `equals()`?**
`==` compares **references** (is it the same object?), or values for primitives. `equals()` compares **content**, as defined by the class.

**What are the four pillars of OOP?**
**Encapsulation** (hide state behind methods), **inheritance** (reuse and extend a base class), **polymorphism** (one interface, many implementations), **abstraction** (expose what, hide how).

**`HashMap` vs `ConcurrentHashMap` vs `Hashtable`?**
`HashMap` isn't thread-safe and allows a `null` key. `ConcurrentHashMap` is thread-safe with fine-grained locking (fast) and doesn't allow `null`. `Hashtable` is legacy: everything is synchronized (slow).

**Intermediate vs terminal stream operations?**
Intermediate operations (`filter`, `map`, `sorted`) return a new stream and are **lazy**. Terminal operations (`collect`, `count`, `forEach`) trigger the processing and end the stream. A stream can be used only once.

**What's the difference between `INNER JOIN` and `LEFT JOIN`?**
`INNER JOIN` returns only rows with a match on both sides. `LEFT JOIN` returns all rows from the left table, with `NULL`s where there's no match.

**What is a database index, and when shouldn't you add one?**
A data structure (usually a B-tree) that speeds up lookups on a column. Skip it on small tables, on columns that are rarely queried and on tables with very heavy writes, because every index slows down inserts and updates.

**What does ACID mean?**
Atomicity, Consistency, Isolation, Durability (section 16.7).

**What is the N+1 problem and how do you fix it?**
Loading a list (1 query) and then a lazy relation for each element (N queries). Fix it with `JOIN FETCH`, `@EntityGraph` or a DTO projection (section 17.3).

**LAZY vs EAGER loading?**
LAZY loads related data when it's accessed, EAGER loads it immediately. Prefer LAZY. `@ManyToOne` and `@OneToOne` are EAGER by default, so change them.

**How does `@Transactional` work, and when doesn't it?**
Spring wraps the bean in a **proxy** that starts a transaction before the method and commits or rolls back after it. It doesn't apply to calls from inside the same class (self-invocation), to non-public methods, or to objects not managed by Spring. It rolls back only on unchecked exceptions by default.

**Why use DTOs instead of returning entities?**
To decouple the API from the database schema, avoid leaking fields, avoid lazy-loading and JSON recursion problems, and validate each use case separately.

**Constructor injection vs field injection?**
Constructor injection makes dependencies explicit, allows `final` fields, works without Spring in unit tests and fails fast if something is missing. Field injection (`@Autowired` on a field) hides dependencies and needs reflection in tests.

**What's the scope of a Spring bean by default?**
**Singleton**: one instance per application context, shared by all requests. That's why services must be stateless. Other scopes: `prototype`, `request`, `session`.

**Authentication vs authorization? 401 vs 403?**
Authentication is who you are (failure: **401**). Authorization is what you can do (failure: **403**).

**How should passwords be stored?**
As a slow, salted hash (BCrypt, Argon2), never in plain text and never with plain MD5/SHA-1.

**Mock vs stub vs spy?**
A **stub** returns prepared answers. A **mock** also lets you verify interactions (Mockito mocks do both). A **spy** wraps a real object and only overrides selected methods.

**Unit test vs integration test?**
A unit test checks one class in isolation (dependencies mocked) and is fast. An integration test checks several parts working together, e.g. with a real database via Testcontainers.

**Docker image vs container?**
An image is a read-only template; a container is a running instance of it. One image can run as many containers.

**Explain the SOLID principles.**
See section 23.2. Have one example of each ready.

**What design patterns have you used?**
Pick 2–3 you can explain with real code, e.g. Builder, Strategy, and Proxy (how `@Transactional` works).

**What's the time complexity of `get` in `ArrayList`, `LinkedList` and `HashMap`?**
O(1), O(n), O(1) on average (O(log n) worst case with treeified buckets).

**What's new in Java 17/21 that you've used?**
Records, sealed classes, pattern matching for `instanceof` and `switch`, text blocks, virtual threads, sequenced collections (section 26).

**When would you use `Optional`?**
As a return type when a value might be missing. Not for fields, parameters or collections.

### 29.4 Other
**A short conversation in English.** Prepare in English: a short self-introduction, a description of your project (what it does, which technologies, the biggest problem you hit and how you solved it), and why you want to program.

---

## 30. Resources: Books, Videos, Links

### Books
1. **Core Java** (PL: *Java. Podstawy*), Cay S. Horstmann (to start)
2. **Clean Code** (PL: *Czysty kod*), Robert C. Martin (after the basics / around HTTP)
3. **The Clean Coder** (PL: *Mistrz czystego kodu*), Robert C. Martin
4. **Clean Architecture** (PL: *Czysta architektura*), Robert C. Martin
5. **Effective Java**, Joshua Bloch, 3rd edition (after a few months of commercial work)

Added suggestions:

6. **Grokking Algorithms**, Aditya Bhargava (a friendly introduction to section 24)
7. **Head First Design Patterns**, Freeman & Robson (section 23)
8. **High-Performance Java Persistence**, Vlad Mihalcea (JPA/Hibernate in depth, once you've built something with it)

### Videos
- Jakub Nabrdalik, *Hexagonal Architecture in real life*: <https://www.youtube.com/watch?v=ILBX9fa9aJo>
- Jakub Nabrdalik, *TDD traps*: <https://www.youtube.com/watch?v=wbAtJlbRhbQ&t=1583s>
- Jakub Kubryński, *JVM Internals*: <https://www.youtube.com/watch?v=rWdgla54bcc>
- Jakub Kubryński, *GC w pigułce* (GC in a nutshell): <https://www.youtube.com/watch?v=LCr3XyHdaZk>
- Adam Dubiel, *Back to threads*: <https://www.youtube.com/watch?v=IYHYk3rgfGI>
- Adam Dubiel, *Klienci HTTP* (HTTP clients): <https://www.youtube.com/watch?v=wTwL1NOLcs0>
- Tomasz Nurkiewicz, *10 Unicode Myths*: <https://www.youtube.com/watch?v=WHWe38CgwuM>
- Regular expressions (Regex): <https://www.youtube.com/watch?v=sa-TUpSx1JA>
- Dependency Injection: <https://www.youtube.com/watch?v=fpGzOkIgDhs>

### Links from the Note
- JDK: <https://adoptium.net/>, <https://aws.amazon.com/corretto/>
- IntelliJ: <https://www.jetbrains.com/idea/download/>
- Course: <https://www.udemy.com/course/java-tutorial/>
- JUnit: <https://docs.junit.org/current/user-guide/> (official), <https://www.baeldung.com/junit-5> (tutorial, also valid for JUnit 6)
- Practice: <https://www.w3resource.com/java-exercises/basic/index.php>, <https://www.w3schools.com/java/exercise.asp?filename=exercise_syntax1>
- Exercises (Google Docs): [easier](https://docs.google.com/document/d/1X642l0MiKHE8wHTnEHfYTxvY_405kAjPctv-J9wLWTE/edit?usp=sharing), [harder](https://docs.google.com/document/d/14-WMrjo4TkjV5UWlw1cKRxSKd86Gi7btPz0iayIYTqA/edit?usp=sharing), [OOP](https://docs.google.com/document/d/1TJAA-X-bzFaM44GLtJ0AIdtXL5Y1CrO6Af2gkbrOQZ4/edit?usp=sharing), [HTTP](https://docs.google.com/document/d/1jVWc10_ouny_u8ArmnElAP6feGMwEtzCGeXTxVLLeMQ/edit)

### Added Links
- Spring guides (short official tutorials): <https://spring.io/guides>
- Spring Boot reference docs: <https://docs.spring.io/spring-boot/>
- Baeldung (articles on almost every Java/Spring topic): <https://www.baeldung.com/>
- SQL practice: <https://sqlbolt.com/>, <https://pgexercises.com/>
- Algorithm practice: <https://leetcode.com/>, <https://www.hackerrank.com/domains/java>
- Testcontainers: <https://testcontainers.com/guides/>
- Docker getting started: <https://docs.docker.com/get-started/>
- Learn Git branching (interactive): <https://learngitbranching.js.org/>

---

## 31. Progress Checklist

**Getting started**
- [ ] JDK 17/21 installed, `JAVA_HOME` set
- [ ] IntelliJ configured, Hello World runs

**Basics**
- [ ] Types, variables, constants, scope
- [ ] Loops, `switch`, `break`/`continue`
- [ ] 1D and 2D arrays, copying
- [ ] Easier exercises written as functions
- [ ] Gradle project + JUnit 6
- [ ] Tests: bubble sort, decimal→binary, palindrome, reversing an array
- [ ] Tests: Fibonacci, GCD, Caesar cipher, factorial, contains, reversing a number, power

**OOP and collections**
- [ ] Classes, constructors, encapsulation, `static`
- [ ] Packages, access modifiers
- [ ] Inheritance, abstract classes, interfaces
- [ ] `toString`, `equals`/`hashCode` (I can explain the contract)
- [ ] `ArrayList`, `LinkedList`, `HashSet`, `HashMap` (I can explain hashing)
- [ ] OOP exercises

**Functional Java and exceptions**
- [ ] Lambdas, Stream API (`filter`, `map`, `collect`)
- [ ] Car `get*()` methods rewritten with streams
- [ ] Checked/unchecked exceptions, `throw`, `try-catch-finally`
- [ ] Own `MyArrayList` + tests

**Web**
- [ ] JSON: serializing an object and a list (Jackson)
- [ ] HTTP: methods, status codes, headers, REST, idempotency
- [ ] HTTP exercises
- [ ] Read *Clean Code*

**Spring + MongoDB**
- [ ] DI, beans, `@Configuration`
- [ ] REST controller with `@PathVariable`, `@RequestParam`, `@RequestHeader`, `@CookieValue`
- [ ] Local MongoDB + Spring Data + CRUD
- [ ] 🎯 Mini REST API project on GitHub

**Tools and testing**
- [ ] Git: status, diff, commit, push, branch, merge
- [ ] Groovy + Spock: first parameterized test

**Databases (added)**
- [ ] SQL: tables, keys, CRUD, JOINs, `GROUP BY`, indexes, transactions
- [ ] Flyway migrations
- [ ] JPA entities and relations, LAZY vs EAGER
- [ ] I can explain and fix the N+1 problem
- [ ] `@Transactional` (including the self-invocation pitfall)
- [ ] Pagination with `Pageable`

**Spring Boot in practice (added)**
- [ ] Package-by-feature structure, DTOs
- [ ] Validation with `@Valid` + consistent error responses
- [ ] Profiles, `@ConfigurationProperties`, secrets in environment variables
- [ ] Logging with SLF4J
- [ ] Swagger / OpenAPI
- [ ] Spring Security: BCrypt, endpoint rules, 401 vs 403

**Testing (added)**
- [ ] Mockito: `@Mock`, `@InjectMocks`, `when`, `verify`
- [ ] AssertJ assertions
- [ ] `@WebMvcTest` with MockMvc
- [ ] Integration test with Testcontainers
- [ ] One feature built with TDD

**Tooling (added)**
- [ ] I can read a `pom.xml` and run Maven builds
- [ ] Dockerfile + `docker compose up` for app + PostgreSQL
- [ ] GitHub Actions running tests on every push
- [ ] IntelliJ debugger: breakpoints, step into/over, evaluate expression

**Fundamentals (added)**
- [ ] Clean code rules, SOLID with examples
- [ ] Builder, Strategy, Factory, Proxy patterns
- [ ] Big-O of common operations and collections
- [ ] ~50 easy LeetCode/HackerRank problems
- [ ] Race conditions, `synchronized`, atomics, `ExecutorService`, `CompletableFuture`
- [ ] `Optional`, records, sealed classes, pattern matching

**🎯 Portfolio**
- [ ] Complete project: Spring Boot + PostgreSQL + validation + security + tests + Docker + CI + README
- [ ] I can explain every decision in it, in English

**Beyond**
- [ ] JVM, GC, servers, Gradle, frontend, Bash, regex
- [ ] Interview questions: I can answer everything in section 29

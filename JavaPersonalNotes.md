# Java – Personal Notes

> My own code from exercises, kept so I can come back to it.

---

## Fuel Calculator (methods, §3.3) – 2026-11-23

**What it practices:** `static` vs instance, `private` helpers, `void` vs return types, overloading, named constants (`static final`), `String.format` with an explicit `Locale`, and a guard clause with an early `return`.

**Method signatures:**
- `litersNeeded(double, double)` (private)
- `tripCost(double, double, double)` (private)
- `tripCost(double, double)`: overload that uses `DEFAULT_FUEL_PRICE`
- `printTrip(String, String, double, double)`

**Call chain:** `printTrip` → `tripCost(2)` → `tripCost(3)` → `litersNeeded`

```java
import java.util.Locale;

public class Main {
    private static final double DEFAULT_FUEL_PRICE = 6.50;
    private static final Locale DEFAULT_LOCALE = Locale.of("pl", "PL");
    public static void main(String[] args) {
        System.out.println("BMW 340i GT");
        printTrip("Poznań", "Warszawa", 311, 9);
        System.out.println();
        System.out.println("Ford Fiesta");
        printTrip("Poznań", "Warszawa", 311, 5);
        System.out.println();
        System.out.println("BMW 340i GT");
        printTrip("Gdańsk", "Kraków", 597, 9);
        System.out.println();
        System.out.println("Ford Fiesta");
        printTrip("Gdańsk", "Kraków", 597, 5);
    }

//    private: an internal calculation step, only used inside this class (by tripCost and printTrip)
    private static double litersNeeded(double distanceKm, double consumptionPer100Km) {
        return distanceKm * consumptionPer100Km / 100;
    }

//    private: only called by the 2-parameter tripCost overload below (printTrip uses that overload, not this one)
    private static double tripCost(double distanceKm, double consumptionPer100Km, double pricePerLiter) {
        return litersNeeded(distanceKm, consumptionPer100Km) * pricePerLiter;
    }

    static double tripCost(double distanceKm, double consumptionPer100Km) {
        return tripCost(distanceKm, consumptionPer100Km, DEFAULT_FUEL_PRICE);
    }

    static void printTrip(String cityLocationA, String cityLocationB, double distanceKm, double consumptionPer100Km) {
        if (consumptionPer100Km <= 0 || distanceKm <= 0) {
            System.out.println("Invalid input");
            return;
        }
        System.out.println(cityLocationA + " -> " + cityLocationB + ": " + String.format(DEFAULT_LOCALE, "%.0f", distanceKm) + "km, " + String.format(DEFAULT_LOCALE, "%.2f", litersNeeded(distanceKm, consumptionPer100Km)) + "L, " + String.format(DEFAULT_LOCALE, "%.2f", tripCost(distanceKm, consumptionPer100Km)) + "PLN");
    }
}
```

**Output:**
```
BMW 340i GT
Poznań -> Warszawa: 311km, 27,99L, 181,94PLN

Ford Fiesta
Poznań -> Warszawa: 311km, 15,55L, 101,08PLN

BMW 340i GT
Gdańsk -> Kraków: 597km, 53,73L, 349,25PLN

Ford Fiesta
Gdańsk -> Kraków: 597km, 29,85L, 194,03PLN
```

---

## Checkpoint 1 – Java Basics (tasks 1.1–1.9 + self-check quiz, §3) – 2026-11-28

**What it practices:** `%` and `if/else` chains (FizzBuzz), loops over arrays (min/max/average, `Integer.MIN_VALUE`/`MAX_VALUE` as starting values), old `switch` with `break` vs the arrow `switch` expression, `char` handling (`Character.isLetter`, `toLowerCase`), prime checking up to `i * i <= n`, counting first and then filling a sized array, 2D arrays (`int[n][n]`, `String.format("%4d")`), tracking two values in one pass (second largest), in-place rotation with `%` to wrap `n`, and boundary-based spiral traversal for non-square matrices.

**Tasks:**
- 1.1 `fizzBuzz(int)` · 1.2 `min` / `max` / `average(int[])` · 1.3 `dayNameOld` / `dayNameNew(int)`
- 1.4 `countLetters(String)` → `{vowels, consonants}` · 1.5 `isPrime(int)`, `primesUpTo(int)`
- 1.6 `multiplicationTable(int)`, `printTable(int[][])` · 1.7 `secondLargest(int[])`
- 1.8 🔴 `rotateRight(int[], int)` · 1.9 🔴 `spiral(int[][])`

**Lessons from 1.9 (spiral):** `m.length` = rows, `m[0].length` = columns. Square test cases hide a swap between them. The `while` condition is only checked at the start of each lap, so steps 3 and 4 need their own `if (top <= bottom)` / `if (left <= right)` guards, or single-row and single-column matrices read the same values twice.

**Quiz takeaways (63%, retry needed):** `==` compares references and `.equals()` compares content. A local variable has no default, so the compiler refuses to read it before it's given a value. A loop variable exists only inside the loop. A compile error means *nothing* runs. `final` locks the variable, not the object it points to. `clone()` / `Arrays.copyOf` make a shallow copy: inner arrays of an `int[][]` stay shared.

```java
import java.util.Arrays;

public class Main {
//    1.1
    static String fizzBuzz(int n) {
        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        } else if (n % 3 == 0) {
            return "Fizz";
        } else if (n % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(n);
    }

//    1.2
    static int min(int[] a) {
        int minHolder = Integer.MAX_VALUE;
        for (int i : a) {
            if (i < minHolder) minHolder = i;
        }
        return minHolder;
    }

    static int max(int[] a) {
        int maxHolder = Integer.MIN_VALUE;
        for (int i : a) {
            if (i > maxHolder) maxHolder = i;
        }
        return maxHolder;
    }

    static double average(int[] a) {
        int sum = 0;
        for (int i : a) sum += i;
        return (double) sum / a.length;
    }

//    1.3
    static String dayNameOld(int dayNumber) {
        String dayName;
        switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Unknown";
                break;
        }
        return dayName;
    }

    static String dayNameNew(int dayNumber) {
        return switch (dayNumber) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Unknown";
        };
    }

//    1.4
    static int[] countLetters(String sentence) {
        int[] letters = {0, 0};
        for (char c : sentence.toCharArray()) {
            c = Character.toLowerCase(c);
            if (Character.isLetter(c)) {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    letters[0]++;
                } else {
                    letters[1]++;
                }
            }
        }
        return letters;
    }

//    1.5
    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        } else if (n == 2) {
            return true;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    static int[] primesUpTo(int n) {
        int primesLocationHolder = 0;
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) {
                primesLocationHolder++;
            }
        }
        int[] primes = new int[primesLocationHolder];
        primesLocationHolder = 0;
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) {
                primes[primesLocationHolder] = i;
                primesLocationHolder++;
            }
        }
        return primes;
    }

//    1.6
    static int[][] multiplicationTable(int n) {
        int[][] table = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                table[i][j] = (i + 1) * (j + 1);
            }
        }
        return table;
    }

    static void printTable(int[][] table) {
        for (int i = 0; i < table.length; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < table[i].length; j++) {
                sb.append(String.format("%4d", table[i][j]));
            }
            System.out.println(sb.toString());
        }
    }

//    1.7
    static int secondLargest(int [] a) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > largest) {
                secondLargest = largest;
                largest = a[i];
            } else if (a[i] > secondLargest && a[i] < largest) {
                secondLargest = a[i];
            }
        }

        return secondLargest;
    }

//    1.8
    static void rotateRight(int[] a, int n) {
        if (a == null || a.length == 0) {
            return;
        }

        n = n % a.length;

        if (n == 0) {
            return;
        }

        int holderInt;
        for (int i = 0; i < n; i++) {
            holderInt = a[a.length - 1];
            for (int j = a.length - 1; j > 0; j--) {
                a[j] = a[j - 1];
            }
            a[0] = holderInt;
        }
    }

//    1.9
    static int[] spiral(int[][] m) {
        if (m == null || m.length == 0) {
            return new int[0];
        }
        int[] result = new int[m.length * m[0].length];
        int next = 0;
        int top = 0;
        int bottom = m.length - 1;
        int left = 0;
        int right = m[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                result[next++] = m[top][i];
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                result[next++] = m[i][right];
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result[next++] = m[bottom][i];
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result[next++] = m[i][left];
                }
                left++;
            }
        }
        return result;
    }


    public static void main(String[] args) {
//        1.1
        for (int i = 1; i <= 100; i++) {
            System.out.println(fizzBuzz(i));
        }

        System.out.println();
//        1.2
        System.out.println("Min " + min(new int[]{1,2,3,4,5,6,7,8,9,10}));
        System.out.println("Max " + max(new int[]{-10,-9,-8,-7,-6,-5,-4,-3,-2,-1}));
        System.out.println("Avg " + average(new int[]{1, 2}));

        System.out.println();
//        1.3
        for (int i = 1; i <= 8; i++) {
            System.out.println(dayNameOld(i));
        }
        for (int i = 1; i <= 8; i++) {
            System.out.println(dayNameNew(i));
        }

        System.out.println();
//        1.4
        System.out.println(Arrays.toString(countLetters("Hello World!")));

        System.out.println();
//        1.5
        System.out.println(isPrime(100));
        System.out.println(Arrays.toString(primesUpTo(100)));
        System.out.println(isPrime(7));
        System.out.println(isPrime(2));
        System.out.println(isPrime(1));

        System.out.println();
//        1.6
        printTable(multiplicationTable(10));

        System.out.println();
//        1.7
        int[] t = {2, 9, 4, 9, 7};
        System.out.println(secondLargest(t));

        System.out.println();
//        1.8
        int[] arr = {1, 2, 3, 4, 5};
        rotateRight(arr, 2);
        System.out.println(Arrays.toString(arr));

        System.out.println();
//        1.9
        System.out.println(Arrays.toString(spiral(new int[][] {{1,2,3},{4,5,6}})));

        System.out.println();
//        Self-check quiz
//        1 - boolean, int, long, float, double, char, short, byte (last 2 i had to check)
//        this int i dont know
        System.out.println(0.1 + 0.2 == 0.3);
//        2 - it doesn't hold the exact value but a close number to it
//        that's why we should use for important stuff like money
//        3 - .equals() checks for content, == checks for object
//        4 - final means it's a const value and can't be changed
//        5 - just the loop
//        6 - if you forget break it also does the next case (you could say it stacks cases)
//        7 - break ends loop continue skips one iteration
        int[] a = {1, 2, 3};
        int[] b = a;
        b[0] = 99;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
//        8 - to make a real copy you would have to copy each value by hand
//        since copying an object only takes a pointer to that object and not values

    }
}
```

**Output** (FizzBuzz lines 1–100 shortened):
```
1
2
Fizz
4
Buzz
Fizz
7
8
Fizz
Buzz
11
Fizz
13
14
FizzBuzz
...
Fizz
97
98
Fizz
Buzz

Min 1
Max -1
Avg 1.5

Monday
Tuesday
Wednesday
Thursday
Friday
Saturday
Sunday
Unknown
Monday
Tuesday
Wednesday
Thursday
Friday
Saturday
Sunday
Unknown

[3, 7]

false
[2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97]
true
true
false

   1   2   3   4   5   6   7   8   9  10
   2   4   6   8  10  12  14  16  18  20
   3   6   9  12  15  18  21  24  27  30
   4   8  12  16  20  24  28  32  36  40
   5  10  15  20  25  30  35  40  45  50
   6  12  18  24  30  36  42  48  54  60
   7  14  21  28  35  42  49  56  63  70
   8  16  24  32  40  48  56  64  72  80
   9  18  27  36  45  54  63  72  81  90
  10  20  30  40  50  60  70  80  90 100

7

[4, 5, 1, 2, 3]

[1, 2, 3, 6, 5, 4]

false
[99, 2, 3]
[99, 2, 3]
```

---

## §4.4 Harder Exercises – Testing Claude's Code (JUnit 6) – 2026-12-01

**What it practices:** writing JUnit tests for code someone else wrote, edge cases (0, 1, negatives, empty array, uppercase, shift 0 / over 26), boundary testing (last valid input + first invalid one), `assertThrows`, comparing `double`s with a `delta`, `long` literals (`L` suffix), one rule per test method, and fixing silent overflow with `Math.addExact` / `multiplyExact`.

**Methods tested:** `fibonacci`, `gcd`, `caesar`, `factorial`, `contains`, `reverseNumber`, `power` (code from the §4.4 sketches in JavaNote.md).

**Bugs my tests found (5, all fixed, red → green):**
- `fibonacci(-5)` returned `-5` instead of throwing → guard `n < 0` placed *before* `if (n < 2) return n`
- `fibonacci(93)` overflowed silently → `Math.addExact(a, b)` in the loop (first tried a hard-coded `n >= 93` check)
- `gcd(12, -18)` and `gcd(-12, -18)` returned `-6` (Java `%` keeps the sign of the left operand) → `Math.abs`
- `factorial(21)` overflowed silently → `Math.multiplyExact`
- `reverseNumber(1000000009)` overflowed silently → `Math.addExact(Math.multiplyExact(r, 10), n % 10)`

**Lessons:**
- Expected values come from math or the spec, **never** from running the code under test. Copying the output (`gcd → -6`, `0.0010000000000000002`) just locks the bug in.
- A test method stops at the first failing assertion, so one failure hides the rest. Keep one rule per test (normal values / negative input / overflow), or use `assertAll`.
- Overflow is tested in pairs: last valid input (`factorial(20)`, `fibonacci(92)`) with `assertEquals`, first invalid one (`21`, `93`) with `assertThrows`.
- `double`: `assertEquals(expected, actual, delta)`, e.g. `1e-9`. Exact powers of 2 only pass by luck.
- A whole-number literal is an `int`: `2432902008176640000` won't compile, `2432902008176640000L` does.
- Name tests after the correct behaviour, not the failure: `shouldCalculateNegativeGCD`, not `shouldFailCalculateGCD`.
- Overflow hides in new places: `Math.abs(Integer.MIN_VALUE)` is still `Integer.MIN_VALUE`, so `gcd(Integer.MIN_VALUE, 0)` is negative. `Math.absExact` throws instead. *(Still open.)*
- A hard-coded `n >= 93` check works ("fail fast") but is a magic number that's only right for `long`. `Math.addExact` finds the limit by itself, so I switched to it.

```java
// Algorithms.java – §4.4 methods (after fixes)
    public static long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        if (n < 2) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) { long t = Math.addExact(a, b); a = b; b = t; }
        return b;
    }

    public static int gcd(int a, int b) {
        return Math.abs(b == 0 ? a : gcd(b, a % b));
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
        for (int i = 2; i <= n; i++) r = Math.multiplyExact(r, i);
        return r;
    }

    public static boolean contains(int[] arr, int value) {
        for (int x : arr) if (x == value) return true;
        return false;
    }

    public static int reverseNumber(int n) {
        int r = 0;
        while (n != 0) { r = Math.addExact(Math.multiplyExact(r, 10), n % 10); n /= 10; }
        return r;
    }

    public static double power(double base, int exp) {
        if (exp < 0) return 1 / power(base, -exp);
        double r = 1;
        for (int i = 0; i < exp; i++) r *= base;
        return r;
    }
```

```java
// AlgorithmsTest.java – §4.4 tests
    @Test
    void shouldCalculateFibonacci() {
        assertEquals(55, Algorithms.fibonacci(10));
        assertEquals(1597, Algorithms.fibonacci(17));
        assertEquals(6765, Algorithms.fibonacci(20));
        assertEquals(1, Algorithms.fibonacci(1));
        assertEquals(0, Algorithms.fibonacci(0));
        assertEquals(7540113804746346429L, Algorithms.fibonacci(92));
    }

    @Test
    void negativeNumberFibonacciException() {
        assertThrows(IllegalArgumentException.class, () -> Algorithms.fibonacci(-5));
    }

    @Test
    void overflowFibonacciException() {
        assertThrows(ArithmeticException.class, () -> Algorithms.fibonacci(93));
    }

    @Test
    void shouldCalculateGCD() {
        assertEquals(6, Algorithms.gcd(12, 18));
        assertEquals(12, Algorithms.gcd(48, 180));
        assertEquals(24000, Algorithms.gcd(4824000, 1896000));
        assertEquals(5, Algorithms.gcd(0, 5));
        assertEquals(5, Algorithms.gcd(5, 0));
    }

    @Test
    void shouldCalculateNegativeGCD() {
        assertEquals(6, Algorithms.gcd(12, -18));
        assertEquals(6, Algorithms.gcd(-12, -18));
    }

    @Test
    void shouldCodeCaesar() {
        assertEquals("khoor zruog", Algorithms.caesar("hello world", 3));
        assertEquals("Khoor, Zruog!", Algorithms.caesar("Hello, World!", 3));
        assertEquals("haahjr ha khdu", Algorithms.caesar("attack at dawn", 7));
        assertEquals("frperg zrffntr", Algorithms.caesar("secret message", 13));
        assertEquals("zab", Algorithms.caesar("abc", -1));
        assertEquals("abc", Algorithms.caesar("xyz", 29));
        assertEquals("abc", Algorithms.caesar("abc", 0));
    }

    @Test
    void shouldCalculateFactorial() {
        assertEquals(120, Algorithms.factorial(5));
        assertEquals(3628800, Algorithms.factorial(10));
        assertEquals(1, Algorithms.factorial(0));
        assertEquals(2432902008176640000L, Algorithms.factorial(20));
        assertEquals(1, Algorithms.factorial(1));

    }

    @Test
    void shouldThrowFactorialException() {
        assertThrows(ArithmeticException.class, () -> Algorithms.factorial(21));
    }

    @Test
    void shouldThrowNegativeFactorialException() {
        assertThrows(IllegalArgumentException.class, () -> Algorithms.factorial(-1));
    }

    @Test
    void shouldContainInt() {
        assertTrue(Algorithms.contains(new int[] {1, 2, 3}, 1));
        assertTrue(Algorithms.contains(new int[] {1, 10, 3}, 10));
        assertFalse(Algorithms.contains(new int[] {1, 2, 3}, 10));
        assertFalse(Algorithms.contains(new int[] {}, 10));
        assertTrue(Algorithms.contains(new int[] {1, 2, 3}, 3));
        assertTrue(Algorithms.contains(new int[] {1, -2, 3}, -2));
    }

    @Test
    void shouldReverseNumbers() {
        assertEquals(321, Algorithms.reverseNumber(123));
        assertEquals(9696,  Algorithms.reverseNumber(6969));
        assertEquals(7312, Algorithms.reverseNumber(2137));
        assertEquals(-45, Algorithms.reverseNumber(-54));
        assertEquals(21, Algorithms.reverseNumber(120));
        assertEquals(0, Algorithms.reverseNumber(0));
        assertEquals(7, Algorithms.reverseNumber(7));
    }

    @Test
    void shouldThrowReverseNumberException() {
        assertThrows(ArithmeticException.class, () -> Algorithms.reverseNumber(1000000009));
    }

    @Test
    void shouldMultiplyToPowerOfN() {
        assertEquals(1048576, Algorithms.power(2, 20));
        assertEquals(10000,  Algorithms.power(10, 4));
        assertEquals(0.5, Algorithms.power(2, -1));
        assertEquals(1.0, Algorithms.power(2, 0));
        assertEquals(0.001, Algorithms.power(0.1, 3), 1e-9);
        assertEquals(1, Algorithms.power(0, 0));
        assertEquals(-8, Algorithms.power(-2, 3));
    }
```

**Output:**
```
BUILD SUCCESSFUL
18 tests completed, 0 failed
```

---

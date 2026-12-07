import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

//    FizzBuzz
    @Test
    void testFizzBuzz() {
        assertEquals("Fizz", Main.fizzBuzz(3));
        assertEquals("Buzz", Main.fizzBuzz(5));
        assertEquals("FizzBuzz", Main.fizzBuzz(15));
        assertEquals("FizzBuzz", Main.fizzBuzz(0));
        assertEquals("FizzBuzz", Main.fizzBuzz(-15));
        assertEquals("7", Main.fizzBuzz(7));
    }

//    Min
    @Test
    void testMin() {
        assertEquals(1, Main.min(new int[] {1, 2, 3}));
        assertEquals(8, Main.min(new int[] {10, 9, 8}));
        assertEquals(0, Main.min(new int[] {10, 0, 10, 0}));
    }

    @Test
    void testNegativeMin() {
        assertEquals(-1, Main.min(new int[] {-1, 0, 1}));
        assertEquals(-7, Main.min(new int[] {-7, -6, -5}));
    }

    @Test
    void testEmptyMin() {
        assertThrows(IllegalArgumentException.class, () -> Main.min(new int[] {}));
    }

//    Max
    @Test
    void testMax() {
        assertEquals(3, Main.max(new int[] {1, 2, 3}));
        assertEquals(0, Main.max(new int[] {-2, -1, 0}));
        assertEquals(10, Main.max(new int[] {10, 0, 10, 0}));
    }

    @Test
    void testNegativeMax() {
        assertEquals(-7, Main.max(new int[] {-10, -7, -10}));
        assertEquals(-5, Main.max(new int[] {-7, -6, -5}));
    }

    @Test
    void testEmptyMax() {
        assertThrows(IllegalArgumentException.class, () -> Main.max(new int[] {}));
    }

//    Average
    @Test
    void testAverage() {
        assertEquals(2, Main.average(new int[] {1, 2, 3}));
        assertEquals(0, Main.average(new int[] {-1, 0, 1}));
        assertEquals(5, Main.average(new int[] {10, 0, 10, 0}));
        assertEquals(1.5, Main.average(new int[] {1, 2}), 1e-9);
    }

    @Test
    void testNegativeAverage() {
        assertEquals(-2, Main.average(new int[] {-3, -2, -1}));
        assertEquals(-5, Main.average(new int[] {-10, 0, -10, 0}));
    }

    @Test
    void testEmptyAverage() {
        assertThrows(IllegalArgumentException.class, () -> Main.average(new int[] {}));
    }

//    DayName
    @Test
    void testDayNameOld() {
        assertEquals("Monday", Main.dayNameOld(1));
        assertEquals("Friday", Main.dayNameOld(5));
        assertEquals("Unknown", Main.dayNameOld(0));
        assertEquals("Unknown", Main.dayNameOld(-15));
        assertEquals("Unknown", Main.dayNameOld(100));
    }

    @Test
    void testDayNameNew() {
        assertEquals("Monday", Main.dayNameNew(1));
        assertEquals("Friday", Main.dayNameNew(5));
        assertEquals("Unknown", Main.dayNameNew(0));
        assertEquals("Unknown", Main.dayNameNew(-15));
        assertEquals("Unknown", Main.dayNameNew(100));
    }

//    CountLetters
    @Test
    void testCountLetters() {
        assertArrayEquals(new int[] {3, 7}, Main.countLetters("Hello World!"));
        assertArrayEquals(new int[] {3, 7}, Main.countLetters("Hello, World!"));
        assertArrayEquals(new int[] {3, 7}, Main.countLetters("HELLO, WORLD!"));
    }

    @Test
    void testEmptyCountLetters() {
        assertArrayEquals(new int[] {0, 0}, Main.countLetters(""));
    }

//    IsPrime
    @ParameterizedTest
    @CsvSource({
            "2, true",
            "3, true",
            "5, true",
            "11, true",
            "23, true",
            "97, true",
            "0, false",
            "1, false",
            "-7, false",
            "4, false",
            "9, false",
            "25, false"
    })
    void testIsPrime(int number, boolean expected) {
        assertEquals(expected, Main.isPrime(number));
    }

//    PrimesUpTo
    @Test
    void testPrimesUpTo() {
        assertArrayEquals(new int[] {2},  Main.primesUpTo(2));
        assertArrayEquals(new int[] {2, 3, 5, 7},  Main.primesUpTo(7));
        assertArrayEquals(new int[] {2, 3, 5, 7, 11, 13, 17, 19, 23}, Main.primesUpTo(23));
    }

    @Test
    void testPrimesDownTo() {
        assertArrayEquals(new int[] {}, Main.primesUpTo(-7));
        assertArrayEquals(new int[] {}, Main.primesUpTo(-11));
        assertArrayEquals(new int[] {}, Main.primesUpTo(0));
    }

//    MultiplicationTable
    @Test
    void testMultiplicationTable() {
        assertArrayEquals(new int[][] {{1,2,3},{2,4,6},{3,6,9}}, Main.multiplicationTable(3));
        assertArrayEquals(new int[][] {{1,2,3,4,5},{2,4,6,8,10},{3,6,9,12,15},{4,8,12,16,20},{5,10,15,20,25}}, Main.multiplicationTable(5));
        assertArrayEquals(new int[][] {}, Main.multiplicationTable(0));
    }

    @Test
    void testNegativeMultiplicationTable() {
        assertThrows(IllegalArgumentException.class, () -> Main.multiplicationTable(-2));
    }

//    FormatTable
    @Test
    void testFormatTable() {
        assertEquals("   1   2   3\n   2   4   6\n   3   6   9", Main.formatTable(Main.multiplicationTable(3)));
    }

    @Test
    void testEmptyFormatTable() {
        assertEquals("",  Main.formatTable(Main.multiplicationTable(0)));
    }

    @Test
    void testNegativeFormatTable() {
        assertEquals("  -1  -2  -3\n  -4  -5  -6\n  -7  -8  -9", Main.formatTable(new int[][] {{-1,-2,-3},{-4,-5,-6},{-7,-8,-9}}));
    }

//    SecondLargest
    @Test
    void testSecondLargest() {
        assertEquals(2, Main.secondLargest(new int[] {1, 2, 3}));
        assertEquals(9, Main.secondLargest(new int[] {8, 9, 9, 10}));
    }

    @Test
    void testZeroSecondLargest() {
        assertEquals(0, Main.secondLargest(new int[] {-1, 0, 1}));
        assertEquals(0, Main.secondLargest(new int[] {-1, 0, 0, 1}));
    }

    @Test
    void testNegativeSecondLargest() {
        assertEquals(-1, Main.secondLargest(new int[] {-2, -1, 0}));
        assertEquals(-2, Main.secondLargest(new int[] {-3, -2, -2, -1}));
        assertEquals(Integer.MIN_VALUE, Main.secondLargest(new int[] {Integer.MIN_VALUE, 5}));
    }

    @Test
    void testEmptySecondLargest() {
        assertThrows(IllegalArgumentException.class, () -> Main.secondLargest(new int[] {}));
    }

    @Test
    void testIllegalArraySecondLargest() {
        assertThrows(IllegalArgumentException.class, () -> Main.secondLargest(new int[] {7, 7}));
        assertThrows(IllegalArgumentException.class, () -> Main.secondLargest(new int[] {5}));
        assertThrows(IllegalArgumentException.class, () -> Main.secondLargest(null));
    }

//    RotateRight
    @Test
    void testRotateRight() {
        int[] arr = {1,2,3,4,5};
        Main.rotateRight(arr, 2);
        assertArrayEquals(new int[] {4,5,1,2,3}, arr);
        arr = new int[] {1,2,3,4,5};
        Main.rotateRight(arr, 6);
        assertArrayEquals(new int[] {5,1,2,3,4}, arr);
        arr = new int[] {1,2,3,4,5};
        Main.rotateRight(arr, arr.length);
        assertArrayEquals(new int[] {1,2,3,4,5}, arr);
    }

    @Test
    void testRotateZeroRight() {
        int[] arr = {1,2,3,4,5};
        Main.rotateRight(arr, 0);
        assertArrayEquals(new int[] {1,2,3,4,5}, arr);
    }

    @Test
    void testRotateNegativeRight() {
        assertThrows(IllegalArgumentException.class, () -> Main.rotateRight(new int[] {1,2,3,4,5}, -2));
        assertThrows(IllegalArgumentException.class, () -> Main.rotateRight(new int[] {1,2,3,4,5}, -6));
    }

    @Test
    void testRotateNullRight() {
        assertThrows(IllegalArgumentException.class, () -> Main.rotateRight(null, 2));
    }

//    Spiral
    @Test
    void testSpiral() {
        assertArrayEquals(new int[] {1,2,3,6,9,6,3,2,4}, Main.spiral(Main.multiplicationTable(3)));
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 10, 15, 20, 25, 20, 15, 10, 5, 4, 3, 2, 4, 6, 8, 12, 16, 12, 8, 6, 9}, Main.spiral(Main.multiplicationTable(5)));
        assertArrayEquals(new int[] {-1,-2,-3,-6,-9,-8,-7,-4,-5}, Main.spiral(new int[][] {{-1,-2,-3},{-4,-5,-6},{-7,-8,-9}}));
    }

    @Test
    void testEmptySpiral() {
        assertArrayEquals(new int[] {}, Main.spiral(new int[][] {}));
    }

    @Test
    void testNotMatrixSpiral() {
        assertThrows(IllegalArgumentException.class, () -> Main.spiral(new int[][] {{1,2,3},{1,2}}));
    }

    @Test
    void testNullSpiral() {
        assertThrows(IllegalArgumentException.class, () -> Main.spiral(new int[][] {null, {1}}));
    }

//    Factorial
    @ParameterizedTest
    @CsvSource({
            "-1, n < 0: -1",
            "-20, n < 0: -20",
            "-100, n < 0: -100"
    })
    void testNegativeFactorial(int n, String expected) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> Main.factorial(n));
        assertEquals(expected, exception.getMessage());
    }

//    Anagrams Checker
    @ParameterizedTest
    @CsvSource({
            "true, Dormitory, Dirty Room",
            "true, Astronomer, moon Starer",
            "true, Listen, Silent",
            "true, heart, EarTh",
            "true, the eyes, they see",
            "true, conversation, voices Rant ON",
            "true, A_BC, CB_A",
            "false, astronomer, moon WalkeR",
            "false, racing Driver, speeding demon",
            "false, abcd, efgh",
            "false, Rick, Morty",
            "false, Arthur_, Morgan_",
            "false, a  a  b, a  bb"
    })
    void testAnagrams(boolean expected, String a, String b) {
        assertEquals(expected, Main.checkForAnagrams(a, b));
    }

    @Test
    void testAnagramsExceptions() {
        assertThrows(IllegalArgumentException.class, () -> Main.checkForAnagrams("   ", "   "));
        assertThrows(IllegalArgumentException.class, () -> Main.checkForAnagrams("XYZ!?", "??!!??"));
        assertThrows(IllegalArgumentException.class, () -> Main.checkForAnagrams("!!!", "ABC"));
        assertThrows(IllegalArgumentException.class, () -> Main.checkForAnagrams("a  b", ""));
        assertThrows(IllegalArgumentException.class, () -> Main.checkForAnagrams("a  b  c", null));
        assertThrows(IllegalArgumentException.class, () -> Main.checkForAnagrams(null, "cbd"));
    }
}

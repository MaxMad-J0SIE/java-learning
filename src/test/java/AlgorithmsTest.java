import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AlgorithmsTest {

    @Test
    void shouldSortArray() {
        assertArrayEquals(new int[] {1,2,3,5}, Algorithms.bubbleSort(new int[] {5, 3, 2, 1}));
    }

    @Test
    void shouldHandleEmptyArray() {
        assertArrayEquals(new int[] {}, Algorithms.bubbleSort(new int[] {}));
    }

    @Test
    void shouldConvertDecimalToBinary() {
        assertEquals("1010", Algorithms.toBinary(10));
        assertEquals("0", Algorithms.toBinary(0));
        assertEquals("10010001", Algorithms.toBinary(145));
    }

    @Test
    void shouldDetectPalindrome() {
        assertTrue(Algorithms.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(Algorithms.isPalindrome("Java"));
        assertFalse(Algorithms.isPalindrome("race a car"));
    }

    @Test
    void shouldReverseArray() {
        assertArrayEquals(new int[] {3, 2, 1}, Algorithms.reverseArr(new int[] {1, 2, 3}));
    }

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
}

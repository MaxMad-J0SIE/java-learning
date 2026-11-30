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
        assertArrayEquals(new int[] {3, 2, 1}, Algorithms.reverse(new int[] {1, 2, 3}));
    }
}

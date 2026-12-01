public class Algorithms {

    public static int[] bubbleSort(int[] arr) {
        int[] a = arr.clone();
        for (int i = 0; i < a.length; i++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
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
            n = n / 2;
        }
        return sb.reverse().toString();
    }

    public static boolean isPalindrome(String s) {
        String clean = s.toLowerCase().replaceAll("[^\\p{L}\\p{N}]", "");
        int left = 0, right = clean.length() - 1;
        while (left < right) {
            if (clean.charAt(left++) != clean.charAt(right--)) return false;
        }
        return true;
    }

    public static int[] reverseArr(int[] arr) {
        int[] r = new int[arr.length];
        for (int i = 0; i < arr.length; i++) r[i] = arr[arr.length - i - 1];
        return r;
    }

//    my own testing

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
}

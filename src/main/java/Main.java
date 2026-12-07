import java.util.Arrays;
import java.util.Locale;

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
        if (a == null || a.length == 0) throw new IllegalArgumentException("Array is empty");
        int minHolder = Integer.MAX_VALUE;
        for (int i : a) {
            if (i < minHolder) minHolder = i;
        }
        return minHolder;
    }

    static int max(int[] a) {
        if (a == null || a.length == 0) throw new IllegalArgumentException("Array is empty");
        int maxHolder = Integer.MIN_VALUE;
        for (int i : a) {
            if (i > maxHolder) maxHolder = i;
        }
        return maxHolder;
    }

    static double average(int[] a) {
        if (a == null || a.length == 0) throw new IllegalArgumentException("Array is empty");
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
        if (n < 0) {
            throw new IllegalArgumentException("Array size cannot be negative");
        }
        int[][] table = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                table[i][j] = (i + 1) * (j + 1);
            }
        }
        return table;
    }

    static String formatTable(int[][] table) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < table.length; i++) {
            for (int j = 0; j < table[i].length; j++) {
                sb.append(String.format("%4d", table[i][j]));
            }
            if (i != table.length - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    static void printTable(String tableText) {
        System.out.println(tableText);
    }

//    1.7
    static int secondLargest(int[] a) {
        if (a == null || a.length == 0) throw new IllegalArgumentException("Array is empty");
        if (a.length == 1) throw new IllegalArgumentException("Array has only one element");
        int largest = a[0];
        int secondLargest = 0;
        boolean foundSecond = false;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > largest) {
                secondLargest = largest;
                largest = a[i];
                foundSecond = true;
            } else if (a[i] < largest && (!foundSecond || a[i] > secondLargest)) {
                secondLargest = a[i];
                foundSecond = true;
            }
        }
        if (!foundSecond) throw new IllegalArgumentException("There is no second largest value");
        return secondLargest;
    }

//    1.8
    static void rotateRight(int[] a, int n) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }

        if (n == 0) {
            return;
        }

        if (n < 0) {
            throw new IllegalArgumentException("Rotate value cannot be negative");
        }

        n = n % a.length;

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
        if (m == null) throw new IllegalArgumentException("Array is empty");
        if (m.length == 0) return new int[0];
        for (int[] row : m) {
            if (row == null || row.length == 0) throw new IllegalArgumentException("Array is not a matrix");
            if (row.length != m[0].length) {
                throw new IllegalArgumentException("Array is not a matrix");
            }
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

//    factorial
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n < 0: " + n);
        long r = 1;
        for (int i = 2; i <= n; i++) r = Math.multiplyExact(r, i);
        return r;
    }

//    anagrams
    static boolean checkForAnagrams(String a, String b) {
        if (a == null || b == null)  throw new IllegalArgumentException("String cannot be null");
        a = a.toLowerCase(Locale.ROOT).replaceAll("[^a-z]", "");
        b = b.toLowerCase(Locale.ROOT).replaceAll("[^a-z]", "");
        if (a.isEmpty() || b.isEmpty())  throw new IllegalArgumentException("String is empty");
        char[] aLetters = a.toCharArray();
        char[] bLetters = b.toCharArray();
        Arrays.sort(aLetters);
        Arrays.sort(bLetters);
        return Arrays.equals(aLetters, bLetters);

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
        printTable(formatTable(multiplicationTable(10)));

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

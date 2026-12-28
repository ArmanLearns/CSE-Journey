import java.util.Arrays;

public class TwoPointers {
    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static void checkReverse(int[] input, int... expected) {
        reverse(input);
        if (!Arrays.equals(input, expected)) {
            throw new AssertionError("Unexpected reversal: " + Arrays.toString(input));
        }
    }

    private static void checkPalindrome(String s, boolean expected) {
        if (isPalindrome(s) != expected) {
            throw new AssertionError("Unexpected palindrome result for " + s);
        }
    }

    public static void main(String[] args) {
        checkReverse(new int[]{2, 4, 6, 8, 10, 12}, 12, 10, 8, 6, 4, 2);
        checkReverse(new int[]{3, 0, -1}, -1, 0, 3);
        checkReverse(new int[]{7}, 7);
        checkReverse(new int[]{});

        checkPalindrome("", true);
        checkPalindrome("x", true);
        checkPalindrome("level", true);
        checkPalindrome("abba", true);
        checkPalindrome("abca", false);
        checkPalindrome("Aa", false);
        checkPalindrome("aba!", false);
        System.out.println("Two pointers: 4 reversal and 7 palindrome checks passed");
    }
}

public class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static void check(String s, boolean expected) {
        if (isPalindrome(s) != expected) {
            throw new AssertionError(s);
        }
    }

    public static void main(String[] args) {
        check("A man, a plan, a canal: Panama", true);
        check("Race Car", true);
        check(".,!", true);
        check("", true);
        check("0P", false);
        check("race a car", false);
        System.out.println("Valid Palindrome: 6 checks passed");
    }
}

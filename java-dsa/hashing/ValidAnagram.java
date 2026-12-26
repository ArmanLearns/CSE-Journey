import java.util.HashMap;

public class ValidAnagram {
    private static HashMap<Character, Integer> counts(String word) {
        HashMap<Character, Integer> frequencies = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            char letter = word.charAt(i);
            frequencies.put(letter, frequencies.getOrDefault(letter, 0) + 1);
        }
        return frequencies;
    }

    public static boolean isAnagram(String s, String t) {
        return s.length() == t.length() && counts(s).equals(counts(t));
    }

    // Both strings must contain only lowercase English letters.
    public static boolean isAnagramLowercase(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] balance = new int[26];
        for (int i = 0; i < s.length(); i++) {
            balance[s.charAt(i) - 'a']++;
            balance[t.charAt(i) - 'a']--;
        }
        for (int count : balance) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    private static void check(boolean expected, String s, String t) {
        if (isAnagram(s, t) != expected || isAnagramLowercase(s, t) != expected) {
            throw new AssertionError("Failed for [" + s + "] and [" + t + "]");
        }
    }

    public static void main(String[] args) {
        check(true, "anagram", "nagaram");
        check(false, "rat", "car");
        check(false, "aab", "abb");
        check(false, "a", "aa");
        check(true, "zaza", "aazz");
        check(true, "", "");
        System.out.println("Valid Anagram: 6 cases passed for both methods");
    }
}

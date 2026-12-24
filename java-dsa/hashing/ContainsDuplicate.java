import java.util.HashSet;

public class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for (int num : nums) {
            if (hs.contains(num)) {
                return true;
            }
            hs.add(num);
        }
        return false;
    }

    private static void check(boolean expected, int... nums) {
        if (containsDuplicate(nums) != expected) {
            throw new AssertionError(java.util.Arrays.toString(nums));
        }
    }

    public static void main(String[] args) {
        check(false);
        check(false, 1);
        check(false, 1, 2, 3, 4);
        check(true, 1, 2, 3, 1);
        check(true, -2, -2, 5);
        System.out.println("Contains Duplicate: 5 checks passed");
    }
}

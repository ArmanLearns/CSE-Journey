import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    // Return two distinct indices, or an empty array if no pair exists.
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            // Only earlier indices are eligible. A single 3 cannot pair with itself.
            long complement = (long) target - nums[i];
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE
                    && hm.containsKey((int) complement)) {
                return new int[]{hm.get((int) complement), i};
            }
            hm.put(nums[i], i);
        }
        return new int[]{};
    }

    private static void check(int[] nums, int target, int... expected) {
        int[] actual = twoSum(nums, target);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(Arrays.toString(nums) + " with target " + target
                    + " returned " + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        check(new int[]{6, 3, 8, 2}, 10, 2, 3);
        check(new int[]{3, 3}, 6, 0, 1);
        check(new int[]{3}, 6);
        check(new int[]{-4, 5, 1}, -3, 0, 2);
        check(new int[]{}, 0);
        check(new int[]{Integer.MAX_VALUE, 1}, Integer.MIN_VALUE);
        System.out.println("Two Sum: 6 checks passed");
    }
}

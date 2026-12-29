import java.util.Arrays;

public class TwoSumII {
    // Input must be sorted in nondecreasing order.
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            long sum = (long) numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            }
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }

    private static void check(int[] numbers, int target, int... expected) {
        int[] actual = twoSum(numbers, target);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        check(new int[]{1, 3, 5, 8, 12, 16}, 13, 1, 5);
        check(new int[]{-5, -2, 4, 7}, 5, 2, 4);
        check(new int[]{3, 3}, 6, 1, 2);
        check(new int[]{3}, 6);
        check(new int[]{1, 2, Integer.MAX_VALUE}, 3, 1, 2);
        System.out.println("Two Sum II: 5 checks passed");
    }
}

# Two pointers moving inward

[TwoPointers.java](TwoPointers.java) uses the same loop for two tasks. Start at index 0 and the last index, then move both pointers inward after handling each pair.

## Reverse an array in place

Save the left value before overwriting it so the swap can put it on the right.

| Left | Right | Array after the swap |
| --- | --- | --- |
| 0 | 5 | `[12, 4, 6, 8, 10, 2]` |
| 1 | 4 | `[12, 10, 6, 8, 4, 2]` |
| 2 | 3 | `[12, 10, 8, 6, 4, 2]` |

The input was `[2, 4, 6, 8, 10, 12]`. After each swap, everything outside the remaining interval is in its final position. For an odd length, the middle element already belongs where it is.

## Check a palindrome

Compare the pair instead of swapping it. For `"abca"`, the two outer letters match, but the next pair is `b` and `c`. Return `false` at that mismatch. Return `true` only once the pointers meet or cross.

The comparison uses Java's `charAt` directly, so case, spaces and punctuation count. Empty strings and single characters have no mismatched pairs.

Both methods handle at most floor(n / 2) pairs, taking O(n) time in the worst case and O(1) extra space.

## Ignore punctuation and case

[Valid Palindrome](ValidPalindrome.java) skips non-alphanumeric characters at either end before comparing lowercase letters or digits. For example, `"Race Car"` reads as `"racecar"`. Digits still count, so `"0P"` fails. The bounds checks let the pointers meet safely even when every character is punctuation.

For the ASCII inputs in [LeetCode 125](https://leetcode.com/problems/valid-palindrome/), this takes O(n) time and O(1) extra space. Each pointer moves in only one direction, and the method builds no cleaned copy.

## Find a pair in a sorted array

[Two Sum II](TwoSumII.java) returns **one-based positions**, as in [LeetCode 167](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/). For `[1, 3, 5, 8, 12, 16]` and target 13, the first sum is 17. Even the smallest partner makes 16 too large. Move the right pointer left, and 1 + 12 gives the answer `[1, 5]`.

If the sum is too small, even the largest remaining partner cannot help the left value. Move the left pointer right. Each move rules out one position, giving O(n) time and O(1) extra space. The method uses a `long` sum to avoid overflow and returns an empty array if no pair exists.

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

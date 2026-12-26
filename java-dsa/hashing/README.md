# Hashing · values, indices and counts

[Two Sum](TwoSum.java) needs an earlier **index**, so the map stores value → index. [Contains Duplicate](ContainsDuplicate.java) only needs to know whether a value appeared before, so a set is enough.

## Two Sum dry run

Find two different indices in `[6, 3, 8, 2]` whose values add up to `10`.

| Index | Value | Needed | Lookup and action |
| --- | --- | --- | --- |
| 0 | 6 | 4 | Missing. Store 6 → 0. |
| 1 | 3 | 7 | Missing. Store 3 → 1. |
| 2 | 8 | 2 | Missing. Store 8 → 2. |
| 3 | 2 | 8 | Found 8 at index 2. Return `[2, 3]`. |

Before each lookup the map contains only earlier positions. This prevents a single `3` from pairing with itself for target `6`. A second `3` can still pair with the first. The example uses a wider integer for subtraction to prevent overflow and returns an empty array when no pair exists.

## Contains Duplicate dry run

For `[1, 2, 3, 1]`, the first three values enter the set. The last lookup finds `1` already present, so the method returns `true`. If the loop finishes, all values were distinct.

Both methods take **O(n)** expected time and **O(n)** auxiliary space in the worst case. An individual hash lookup takes expected O(1) time. The full scan may make n lookups.

## Valid Anagram dry run

[Valid Anagram](ValidAnagram.java) needs the **count** of each letter. A set loses that information. For example, `aab` and `abb` both contain exactly the letters `a` and `b`.

| Letter | Count in `aab` | Count in `abb` | Difference |
| --- | --- | --- | --- |
| a | 2 | 1 | +1 |
| b | 1 | 2 | −1 |

Both methods reject unequal lengths first. The map version uses `getOrDefault` to start each count at zero. The maps fail the `equals` check because the same keys have different counts.

For lowercase English letters, `letter - 'a'` gives an index from 0 to 25. The array version adds one for each letter in the first string and subtracts one for each letter in the second. Every slot must end at zero. Here the two differences sum to zero, but neither slot is zero.

For this fixed alphabet, both methods use **O(1)** auxiliary space. The maps take **O(n)** expected time and the array takes **O(n)** time for strings of length n.

Related problems include [LeetCode 1](https://leetcode.com/problems/two-sum/), [LeetCode 217](https://leetcode.com/problems/contains-duplicate/) and [LeetCode 242](https://leetcode.com/problems/valid-anagram/).

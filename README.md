# CSE Journey

Runnable Java and Python examples, with short explanations of the algorithms and operating system concepts behind them.

## Explore by topic

| Topic | Example | Key idea |
| --- | --- | --- |
| Java · Hash maps | [Two Sum](java-dsa/hashing/TwoSum.java) | Look up the complement before storing the current index. |
| Java · Sets | [Contains Duplicate](java-dsa/hashing/ContainsDuplicate.java) | Stop at the first value already in the set. |
| Java · Frequencies | [Valid Anagram](java-dsa/hashing/ValidAnagram.java) | Compare letter counts using two maps or one array. |
| Java · Two pointers | [Array reversal and palindrome checks](java-dsa/two-pointers/README.md) | Swap or compare pairs from opposite ends. |
| Java · Two pointers | [Valid Palindrome](java-dsa/two-pointers/ValidPalindrome.java) | Skip punctuation and compare without regard to case. |
| Java · Sorted arrays | [Two Sum II](java-dsa/two-pointers/TwoSumII.java) | Use the sum to rule out one endpoint at a time. |
| Python · Functions | [Serving calculator](python/nutrition/README.md) | Sum calories and protein across entries, including repeated foods. |
| Python · Files | [Save and reload entries](python/nutrition/README.md#save-and-reload-entries) | Append whole servings and recover valid rows. |
| Operating systems | [Process states and context switches](cs-core/operating-systems/process-states.md) | Trace how the OS pauses and resumes a process. |

The [hashing walkthrough](java-dsa/hashing/README.md) traces the three hashing algorithms and compares the data each one stores. More Java examples on arrays and sorting are in [DSA-Java](https://github.com/ArmanLearns/DSA-Java).

## Run the examples and tests

Use JDK 11 or newer and Python 3.9 or newer. Run these commands from the repository root. No external packages are required.

```sh
java java-dsa/hashing/TwoSum.java
java java-dsa/hashing/ContainsDuplicate.java
java java-dsa/hashing/ValidAnagram.java
java java-dsa/two-pointers/TwoPointers.java
java java-dsa/two-pointers/ValidPalindrome.java
java java-dsa/two-pointers/TwoSumII.java
python3 python/nutrition/servings.py
python3 -m unittest discover -s python/nutrition -v
```

On Windows, use `py -3` in place of `python3` if needed.

The Java programs check 39 cases, including repeated values, empty inputs, unequal letter counts and integer overflow. The [Python tests](python/nutrition/test_servings.py) cover single servings, repeated foods, empty lists and invalid entries.

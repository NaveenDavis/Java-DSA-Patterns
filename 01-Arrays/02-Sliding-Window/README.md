# Sliding Window

## Core idea

Maintain a contiguous range and update its state as the range moves. Instead of recalculating every window, add the incoming element and remove the outgoing element.

## Common variations

- **Fixed-size window:** the window length is known, such as the maximum sum of k consecutive elements.
- **Variable-size window:** expand and shrink the range while maintaining a condition.
- **Frequency window:** maintain counts for characters or values inside the current range.

## Recognition clues

Look for contiguous subarrays or substrings and questions asking for the longest, shortest, maximum or minimum range satisfying a condition.

**Important:** the standard expand/shrink approach often relies on a monotonic condition (commonly non-negative values). Negative numbers can invalidate the usual shrinking logic.

## Starter problems

| Problem | Difficulty | Variation | Status |
|---|---|---|---|
| [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Easy | Fixed-size | Not started |
| [Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) | Medium | Fixed-size | Not started |
| [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | Medium | Variable-size | Not started |
| [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Variable-size + Map | Not started |
| [Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Medium | Fixed-size + Frequency | Not started |
| [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | Hard | Variable-size + Frequency | Not started |

For each solution, document the window boundaries, state maintained, expansion condition, shrink condition and complexity.

---
Back to [Arrays](../README.md) · [Repository home](../../README.md)

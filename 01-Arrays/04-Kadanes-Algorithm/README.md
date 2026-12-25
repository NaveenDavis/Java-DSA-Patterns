# Kadane's Algorithm

## Core idea

Find the maximum sum of a non-empty contiguous subarray in linear time by tracking the best sum ending at the current position and the best sum found anywhere so far. At each element, decide whether to extend the previous subarray or start a new one.

## Recognition clues

The problem asks for the maximum or minimum sum of a contiguous subarray, often in a one-dimensional array.

## Starter problems

| Problem | Difficulty | Status |
|---|---|---|
| [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Not started |
| [Maximum Sum Circular Subarray](https://leetcode.com/problems/maximum-sum-circular-subarray/) | Medium | Not started |

**Edge case:** initialize from the first element (or an equivalent approach) so an all-negative array returns its largest element rather than zero.

---
Back to [Arrays](../README.md) · [Repository home](../../README.md)

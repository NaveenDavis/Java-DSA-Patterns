# Prefix Sum

## Core idea

A prefix sum stores cumulative totals so a range sum can be calculated from two prefix values rather than summing the range repeatedly.

For an array `a`, define `prefix[i]` as the sum of elements before index `i`. Then the sum from `l` through `r` is `prefix[r + 1] - prefix[l]`.

## Common variations

- Prefix array for repeated range-sum queries.
- Running sum for one-pass calculations.
- Prefix Sum + HashMap to count subarrays with a target sum.
- Prefix and suffix aggregates for product or contribution problems.

## Recognition clues

- Many range-sum queries.
- Count or find contiguous subarrays with a target sum.
- Compare cumulative totals or balances.

Prefix Sum + HashMap is useful when values may be negative and a simple sliding-window condition is not monotonic.

## Starter problems

| Problem | Difficulty | Status |
|---|---|---|
| [Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/) | Easy | Not started |
| [Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | Easy | Not started |
| [Range Sum Query — Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | Easy | Not started |
| [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | Not started |
| [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Not started |

---
Back to [Arrays](../README.md) · [Repository home](../../README.md)

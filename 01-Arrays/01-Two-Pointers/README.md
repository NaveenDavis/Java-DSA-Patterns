# Two Pointers

## 1. What is the pattern?

The Two Pointers technique uses two indexes to inspect or process a collection. Pointers may move towards each other, move in the same direction at different speeds, or represent the current boundaries of a range. With the right input properties, it can reduce a nested-loop solution to a linear scan.

## 2. When should you consider it?

- The input is sorted, or sorting is allowed.
- The problem asks for a pair or triplet satisfying a condition.
- You need to compare values from opposite ends.
- You need to remove or compact elements in-place.
- A slow pointer can represent the next position to write to.

Two Pointers is not automatically correct for every array problem. Explain why moving a pointer cannot skip a valid answer.

## 3. Common variations

| Variation | How it works | Typical use |
|---|---|---|
| Opposite-direction | Start at left and right boundaries; move inward | Pair sum in sorted array, palindrome |
| Same-direction / slow-fast | Both move forward at different speeds | Remove duplicates, partition |
| Read / write | Read each item and write accepted values at a slower index | In-place filtering |
| Multiple pointers | Use three indexes, often after sorting | 3Sum |

## 4. Problem-solving steps

1. Define what each pointer represents.
2. State the invariant that remains true after each move.
3. Decide when to move the left pointer.
4. Decide when to move the right pointer.
5. Check termination and duplicate handling.
6. Analyze time and auxiliary space.

## 5. Starter problems

| Problem | Difficulty | Variation | Status |
|---|---|---|---|
| [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Opposite-direction | Not started |
| [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | Opposite-direction | Not started |
| [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Easy | Slow / fast | Not started |
| [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Read / write | Not started |
| [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Opposite-direction | Not started |
| [3Sum](https://leetcode.com/problems/3sum/) | Medium | Multiple pointers | Not started |
| [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | Two boundaries | Not started |

## 6. Java solutions

Add one class per problem in this directory. Include the problem link, a short approach explanation, time complexity, auxiliary space complexity and edge cases. Suggested filenames: `ValidPalindrome.java`, `TwoSumII.java`, `RemoveDuplicatesFromSortedArray.java`, `MoveZeroes.java`, `ContainerWithMostWater.java`, `ThreeSum.java`, `TrappingRainWater.java`.

## 7. Revision questions

1. Why does sorted input make opposite-direction pointers useful?
2. What invariant tells you which pointer to move?
3. When is slow / fast better than opposite-direction pointers?
4. How do you avoid duplicate triplets in 3Sum?
5. Why is auxiliary space O(1) for many in-place solutions?

---
Back to [Arrays](../README.md) · [Repository home](../../README.md)


## Example implementation

Start with [Two Sum II — Java solution](./TwoSumII.java), then read the [problem walkthrough and dry run](./TwoSumII-Notes.md). Use this as the template for documenting the next problems in this pattern.

# Two Sum II — Problem Walkthrough

- **LeetCode:** [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- **Topic:** Arrays
- **Pattern:** Two Pointers
- **Variation:** Opposite-direction pointers
- **Difficulty:** Medium

## 1. Understand the problem

You are given an integer array sorted in non-decreasing order and a target value. Find two different elements whose sum equals the target, then return their positions using **1-based indexing**.

Example:

```text
numbers = [2, 7, 11, 15]
target  = 9
answer  = [1, 2]
```

The values 2 and 7 add up to 9. Their positions are 1 and 2.

Important details:
- The input is already sorted.
- You cannot use the same element twice.
- Exactly one valid answer is guaranteed.
- The required extra space is constant, O(1).

## 2. Recognize the pattern

The important clue is **the array is sorted** and we need to find a pair.

A brute-force approach checks every pair using two loops, which takes O(n²) time. A HashMap solution is possible for the general Two Sum problem, but it uses O(n) extra space.

Because this array is sorted, we can use two pointers from opposite ends. This gives O(n) time and O(1) auxiliary space.

## 3. Intuition

Initialize:
- `left = 0` — first element.
- `right = numbers.length - 1` — last element.

Compare `numbers[left] + numbers[right]` with the target.

| Condition | Action | Why? |
|---|---|---|
| sum == target | Return both positions | Pair found |
| sum < target | `left++` | Need a larger value; moving left right increases or preserves the value |
| sum > target | `right--` | Need a smaller value; moving right left decreases or preserves the value |

Continue while `left < right`, so the same element is never used twice.

## 4. Dry run

Input: `numbers = [2, 7, 11, 15]`, `target = 9`

| Step | left | right | Values | Sum | Decision |
|---|---:|---:|---|---:|---|
| 1 | 0 | 3 | 2 + 15 | 17 | Too large → right-- |
| 2 | 0 | 2 | 2 + 11 | 13 | Too large → right-- |
| 3 | 0 | 1 | 2 + 7 | 9 | Match → return [1, 2] |

The pointers use zero-based indexes internally, but the answer must be 1-based. That is why the return statement uses `left + 1` and `right + 1`.

## 5. Java solution

See [TwoSumII.java](./TwoSumII.java) for the complete implementation.

Core logic:

```java
int left = 0;
int right = numbers.length - 1;

while (left < right) {
    int sum = numbers[left] + numbers[right];

    if (sum == target) {
        return new int[] { left + 1, right + 1 };
    } else if (sum < target) {
        left++;
    } else {
        right--;
    }
}
```

## 6. Complexity analysis

- **Time: O(n)** — in every iteration, one pointer moves inward. Each pointer can move at most n times.
- **Auxiliary space: O(1)** — only two pointer variables and a sum are maintained.

## 7. Edge cases to remember

- The pair is at the beginning or end of the array.
- The array contains negative values.
- The array contains duplicate values.
- The answer uses 1-based indexes, not Java's zero-based indexes.
- Do not move both pointers in one iteration unless the sum matches.

## 8. What to remember from this problem

The key lesson is not just how to solve Two Sum II. It is how sorted order allows us to eliminate impossible candidates safely.

When a problem involves a sorted array and a pair condition, ask yourself:
1. Can two pointers replace nested loops?
2. What does the current sum tell me?
3. Which pointer can move without skipping a valid answer?

## 9. Self-review checklist

- [ ] I can explain why the left pointer moves when the sum is too small.
- [ ] I can explain why the right pointer moves when the sum is too large.
- [ ] I understand why the loop condition is `left < right`.
- [ ] I remember the 1-based output requirement.
- [ ] I can write the solution again without looking.
- [ ] I can explain O(n) time and O(1) auxiliary space.

---
[Back to Two Pointers](./README.md) · [Arrays](../README.md) · [Repository home](../../README.md)

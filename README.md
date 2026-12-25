# Java DSA Patterns

A structured, pattern-first collection of **Data Structures and Algorithms solutions in Java**. The goal is to recognize problem patterns, choose an efficient approach, analyze complexity, and explain solutions clearly in interviews.

> Learn the pattern first. Solve with intent. Revisit until the approach becomes natural.

## Learning workflow

For each pattern: **Understand** the intuition → **Recognize** its clues → **Practice** easy-to-medium problems → **Explain** the approach and complexity → **Revise** without looking at the old solution.

## Pattern roadmap

| # | Topic | Patterns / techniques | Status |
|---|---|---|---|
| 01 | [Arrays](./01-Arrays/README.md) | Two Pointers, Sliding Window, Prefix Sum, Kadane's Algorithm, Array Traversal | In progress |
| 02 | [Strings](./02-Strings/README.md) | Frequency Counting, Two Pointers, String Sliding Window, Palindrome | Planned |
| 03 | [Hashing](./03-Hashing/README.md) | HashMap / HashSet, Frequency Map, Prefix Sum + HashMap | Planned |
| 04 | [Binary Search](./04-Binary-Search/README.md) | Classic Search, Bounds, Rotated Array, Search on Answer | Planned |
| 05 | [Linked List](./05-Linked-List/README.md) | Fast & Slow Pointers, Reversal, Merge | Planned |
| 06 | [Stack and Queue](./06-Stack-Queue/README.md) | Monotonic Stack, Parentheses, Queue / Deque | Planned |
| 07 | [Recursion and Backtracking](./07-Recursion-Backtracking/README.md) | Subsets, Permutations, Combination Search, Grid Search | Planned |
| 08 | [Trees](./08-Trees/README.md) | DFS, BFS, BST, Lowest Common Ancestor | Planned |
| 09 | [Heap and Priority Queue](./09-Heap-Priority-Queue/README.md) | Top K, K-way Merge, Two Heaps | Planned |
| 10 | [Graphs](./10-Graphs/README.md) | BFS, DFS, Topological Sort, Union-Find, Shortest Path | Planned |
| 11 | [Greedy](./11-Greedy/README.md) | Sorting + Greedy Choice, Intervals | Planned |
| 12 | [Dynamic Programming](./12-Dynamic-Programming/README.md) | 1D, Grid, Knapsack, Subsequences, DP on Strings | Planned |
| 13 | [Trie](./13-Trie/README.md) | Prefix Search, Word Dictionary, Bitwise Trie | Planned |
| 14 | [Bit Manipulation](./14-Bit-Manipulation/README.md) | XOR, Bit Masks, Set / Clear / Toggle Bits | Planned |
| 15 | [Math and Number Theory](./15-Math-Number-Theory/README.md) | GCD, Prime Checks, Modular Arithmetic | Planned |
| 16 | [Intervals](./16-Intervals/README.md) | Merge, Overlap, Scheduling | Planned |
| 17 | [Matrix](./17-Matrix/README.md) | Traversal, Grid BFS / DFS, Matrix Search | Planned |

This is a curated learning roadmap, not a fixed taxonomy. Some patterns naturally appear in multiple topics.

## Problem status

Use these labels in each pattern tracker: **Not started**, **Attempted**, **Solved**, **Needs revision**, and **Re-solved**.

## Java solution conventions

- Keep one problem solution per `.java` file.
- Include the problem source link, pattern, approach and key learning.
- State time complexity and auxiliary space complexity.
- Test edge cases and prefer readable, interview-ready Java.

Example header:

```java
/**
 * Problem: Two Sum II
 * Pattern: Two Pointers
 * Source: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 *
 * Approach: Use two pointers on the sorted input and move one pointer
 * according to whether the current sum is too small or too large.
 * Time: O(n) | Auxiliary Space: O(1)
 */
```

## Daily practice routine

1. Review one pattern for 5–10 minutes.
2. Attempt a problem independently before looking at hints.
3. Explain why the pattern fits the constraints.
4. Implement, test edge cases and analyze complexity.
5. Commit meaningful progress with a descriptive message.

Suggested commit messages:

```text
feat(arrays): add two pointers - two sum II
docs(sliding-window): explain fixed window technique
fix(binary-search): handle duplicate boundaries
```

## Repository structure

```text
Java-DSA-Patterns/
├── 01-Arrays/
├── 02-Strings/
├── 03-Hashing/
├── 04-Binary-Search/
├── 05-Linked-List/
├── 06-Stack-Queue/
├── 07-Recursion-Backtracking/
├── 08-Trees/
├── 09-Heap-Priority-Queue/
├── 10-Graphs/
├── 11-Greedy/
├── 12-Dynamic-Programming/
├── 13-Trie/
├── 14-Bit-Manipulation/
├── 15-Math-Number-Theory/
├── 16-Intervals/
└── 17-Matrix/
```

## References

- [LeetCode](https://leetcode.com/problemset/)
- [NeetCode Roadmap](https://neetcode.io/roadmap)
- [Rising Brain — Pattern Wise Sheet](https://risingbrain.org/sheet/pattern-wise-sheet)

Problem lists can evolve. Links point to the original problem statements; implementations in this repository are personal Java solutions.

---
Maintained by [Naveen Davis](https://github.com/NaveenDavis).

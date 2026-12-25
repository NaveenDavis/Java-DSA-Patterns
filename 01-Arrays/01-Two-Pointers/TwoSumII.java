/**
 * LeetCode 167: Two Sum II - Input Array Is Sorted
 * Problem: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 * Pattern: Arrays -> Two Pointers -> Opposite Direction
 * Difficulty: Medium
 *
 * Approach:
 * The array is sorted, so start with one pointer at each end.
 * - If the sum is smaller than target, move left forward to increase it.
 * - If the sum is larger than target, move right backward to decrease it.
 * - If the sum matches target, return the 1-based positions.
 *
 * Time Complexity: O(n)
 * Auxiliary Space Complexity: O(1)
 */
class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                // LeetCode expects 1-based indexes.
                return new int[] { left + 1, right + 1 };
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        // The problem guarantees exactly one solution.
        return new int[] { -1, -1 };
    }
}

# 108. Convert Sorted Array to Binary Search Tree

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/)

## Approach
Since the array is already sorted, the middle element is the perfect root for a balanced BST — it splits the remaining values into two roughly equal halves (smaller values on the left, larger on the right).

I used a recursive helper `build(nums, left, right)` that:
1. Returns `null` if the range is empty (`left > right`).
2. Picks `mid = left + (right - left) / 2` as the root.
3. Recursively builds the left subtree from `[left, mid - 1]` and the right subtree from `[mid + 1, right]`.

Because every split is roughly even, the resulting tree is guaranteed to be height-balanced without any extra balancing logic.

## Complexity
- **Time Complexity:** O(n) - Each element in the array becomes a node exactly once.
- **Space Complexity:** O(log n) - The recursion stack goes as deep as the tree height, which is O(log n) for a balanced tree. (The output tree itself uses O(n) space, but that's not counted as extra space.)

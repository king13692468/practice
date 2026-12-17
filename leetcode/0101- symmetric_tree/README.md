# 101. Symmetric Tree

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/symmetric-tree/)

## Approach
A tree is symmetric if its left subtree is a mirror image of its right subtree.

I wrote a recursive helper `isMirror(left, right)` that checks whether two subtrees are mirrors of each other:
- If both nodes are `null`, they match.
- If only one is `null`, they don't.
- If their values differ, they don't.
- Otherwise, we compare them **crossed over**: the left child's left subtree must mirror the right child's right subtree, and the left child's right subtree must mirror the right child's left subtree.

This is very similar to the "Same Tree" problem, except we swap the left/right comparisons.

## Complexity
- **Time Complexity:** O(n) - We visit every node in the tree exactly once.
- **Space Complexity:** O(h) - The recursion stack goes as deep as the height of the tree `h`. Worst case (skewed tree) is O(n).

# 104. Maximum Depth of Binary Tree

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/maximum-depth-of-binary-tree/)

## Approach
I used a simple recursive approach. The depth of a tree is `1 + max(depth of left subtree, depth of right subtree)`.

If the node is `null`, the depth is `0`. Otherwise, I recursively find the depth of both the left and right subtrees, take the larger one, and add `1` to account for the current node itself.

## Complexity
- **Time Complexity:** O(n) - We visit every node in the tree exactly once.
- **Space Complexity:** O(h) - The recursion stack goes as deep as the height of the tree `h`. In the worst case (a completely skewed tree), this is O(n).

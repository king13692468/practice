# 94. Binary Tree Inorder Traversal

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/binary-tree-inorder-traversal/)

## Approach
I used a recursive Depth-First Search (DFS) approach. An inorder traversal follows the pattern: Left -> Root -> Right.

The helper function first recursively visits the left child, then adds the current node's value to the result list, and finally recursively visits the right child. If a node is null, it returns immediately as the base case.

*(Note: You can also solve this iteratively using an explicit Stack, which is a great follow-up exercise, but the recursive approach is the most intuitive).*

## Complexity
- **Time Complexity:** O(n) - We visit every node in the tree exactly once.
- **Space Complexity:** O(n) - In the worst case (a completely skewed tree), the recursion stack will hold `n` calls. The result list also stores `n` elements.

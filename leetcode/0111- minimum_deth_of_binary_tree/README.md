# 111. Minimum Depth of Binary Tree

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/minimum-depth-of-binary-tree/)

## Approach
The tricky part here is the definition of a leaf: a node with **no children**. If a node has only one child, we cannot treat the missing side as depth 0 — that would make the tree look shorter than it is.

I handled this with three cases in the recursion:
1. If `root.left == null`, the shortest path must go through the right child.
2. If `root.right == null`, the shortest path must go through the left child.
3. If both children exist, take `1 + min(left depth, right depth)`.

## Complexity
- **Time Complexity:** O(n) - We visit every node in the tree at most once.
- **Space Complexity:** O(h) - The recursion stack goes as deep as the height of the tree `h`. Worst case (skewed tree) is O(n).

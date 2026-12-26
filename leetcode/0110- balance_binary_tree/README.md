# 110. Balanced Binary Tree

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/balanced-binary-tree/)

## Approach
A tree is height-balanced if, for every node, the height difference between its left and right subtrees is at most `1`.

Instead of computing the height of each node separately (which would be O(n²) in a skewed tree), I used a single post-order recursive pass. The helper `checkHeight(node)` returns the height of the subtree if it's balanced, or `-1` if it detects an imbalance.

The function:
1. Recursively gets the height of the left and right subtrees.
2. If either returns `-1`, it propagates `-1` upward immediately (early exit).
3. If `|leftHeight - rightHeight| > 1`, it returns `-1`.
4. Otherwise, it returns `1 + max(leftHeight, rightHeight)`.

The main method simply checks whether the helper returned `-1`.

## Complexity
- **Time Complexity:** O(n) - Each node is visited exactly once.
- **Space Complexity:** O(h) - The recursion stack goes as deep as the height of the tree `h`. Worst case (skewed tree) is O(n).

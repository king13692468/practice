# 100. Same Tree

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/same-tree/)

## Approach
I used a recursive approach to compare the two trees node by node. 

At each step, I checked four things:
1. If both nodes are `null`, they match.
2. If only one is `null`, they don't match.
3. If both exist but their values differ, they don't match.
4. Otherwise, the current nodes match, so I recursively check the left subtrees and right subtrees.

Both the left and right subtrees must return `true` for the whole tree to be considered the same.

## Complexity
- **Time Complexity:** O(min(n, m)) - We visit nodes in both trees until we find a mismatch or finish the smaller tree. Worst case is O(n) where `n` is the number of nodes.
- **Space Complexity:** O(h) - The recursion stack goes as deep as the height of the tree `h`. In the worst case (skewed tree), this is O(n).

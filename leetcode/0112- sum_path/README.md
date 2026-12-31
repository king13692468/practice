# 112. Path Sum

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/path-sum/)

## Approach
I used a top-down recursive approach. At each node, I subtract its value from `targetSum` to track what's left to reach zero.

The base cases:
- If the node is `null`, return `false` — no path here.
- If the node is a **leaf** (`left == null && right == null`), return `targetSum == 0`. Only a true leaf (no children) can end a valid path.

Otherwise, I recursively check if either the left or right subtree can complete the remaining sum.

The key trap is a node with only one child — it's not a leaf, so we must keep going and not treat the remaining sum reaching 0 as success.

## Complexity
- **Time Complexity:** O(n) - We visit each node at most once.
- **Space Complexity:** O(h) - The recursion stack goes as deep as the tree height `h`. Worst case (skewed tree) is O(n).

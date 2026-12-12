# 83. Remove Duplicates from Sorted List

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/remove-duplicates-from-sorted-list/)

## Approach
Because the linked list is already sorted, all duplicate values are adjacent to each other. I used a single pointer (`current`) to traverse the list.

At each node, I compared its value to the next node's value. If they matched, I bypassed the duplicate by changing `current.next` to `current.next.next`. If they didn't match, I simply moved the pointer forward. This modifies the list in-place without creating any new nodes.

## Complexity
- **Time Complexity:** O(n) - We traverse the linked list of length `n` exactly once.
- **Space Complexity:** O(1) - We only use a single pointer variable, modifying the existing nodes in place.

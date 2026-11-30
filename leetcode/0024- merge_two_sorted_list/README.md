# 21. Merge Two Sorted Lists

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/merge-two-sorted-lists/)

## Approach
I used a two-pointer approach with a "dummy" node. The dummy node acts as a placeholder to easily build the new merged list without worrying about edge cases for the first node. 

I looped through both lists as long as neither was null. At each step, I compared the current values and attached the smaller node to my new list, moving the pointer of that specific list forward. Once one list ran out of nodes, I simply attached the remainder of the other list to the end of the merged list.

## Complexity
- **Time Complexity:** O(n + m) - Where `n` and `m` are the lengths of the two lists. We iterate through every node exactly once.
- **Space Complexity:** O(1) - We only rearranged the existing nodes using pointers. We didn't allocate any new nodes (except for the single dummy node).

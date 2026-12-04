# 27. Remove Element

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/remove-element/)

## Approach
I used a two-pointer approach to modify the array in-place. 

One pointer (`k`) acts as the write index, keeping track of where the next valid number (not equal to `val`) should go. The other pointer (`i`) scans through the array. If `nums[i]` is not `val`, I overwrite the element at index `k` with `nums[i]` and increment `k`. 

This effectively shifts all the "good" elements to the front of the array. At the end, `k` represents the new length of the valid elements.

## Complexity
- **Time Complexity:** O(n) - We iterate through the array of length `n` exactly once.
- **Space Complexity:** O(1) - We are modifying the array in-place and only using a couple of integer variables.

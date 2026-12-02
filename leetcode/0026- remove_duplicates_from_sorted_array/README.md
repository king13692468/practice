# 26. Remove Duplicates from Sorted Array

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)

## Approach
Since the array is already sorted, all duplicate numbers are right next to each other. I used a two-pointer approach to modify the array in-place. 

One pointer (`i`) scans through the array from start to finish. The other pointer (`k`) keeps track of the position where the next unique number should be placed. Whenever `i` finds a number that is different from the last unique number (`nums[k - 1]`), we write it at index `k` and increment `k`. 

At the end, `k` represents the total count of unique elements.

## Complexity
- **Time Complexity:** O(n) - We only loop through the array once.
- **Space Complexity:** O(1) - We are modifying the array in-place without using any extra memory.

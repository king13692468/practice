# 88. Merge Sorted Array

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/merge-sorted-array/)

## Approach
To avoid overwriting elements in `nums1` before we've compared them, I used a backward two-pointer approach.

I placed one pointer at the end of the actual elements in `nums1` (`p1 = m - 1`), one at the end of `nums2` (`p2 = n - 1`), and a write pointer at the very end of `nums1` (`p = m + n - 1`). 

I compared the numbers at `p1` and `p2`, placing the larger one at index `p`, and moving the respective pointers backward. This continues until all elements from `nums2` are merged. If there are leftover elements in `nums1`, they are already in their correct positions at the beginning.

## Complexity
- **Time Complexity:** O(m + n) - We process each element from both arrays at most once.
- **Space Complexity:** O(1) - The merge is done entirely in-place using a few pointer variables.

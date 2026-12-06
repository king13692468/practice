# 35. Search Insert Position

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/search-insert-position/)

## Approach
The problem requires an O(log n) solution, which tells us to use a Binary Search. 

I set up two pointers, `left` and `right`, at the beginning and end of the array. I calculate the middle index and compare the middle element to the target. If it matches, I return the index. If the middle element is smaller, I move `left` up. If it's larger, I move `right` down. 

If the target is not found, the loop ends. At this point, the `left` pointer will be sitting exactly at the index where the target should be inserted to maintain the sorted order.

## Complexity
- **Time Complexity:** O(log n) - The search space is divided in half with each iteration.
- **Space Complexity:** O(1) - We only use a few variables for the pointers and the middle calculation.

# 58. Length of Last Word

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/length-of-last-word/)

## Approach
Instead of splitting the string into an array of words (which uses extra memory), I scanned the string from right to left. 

First, I used a pointer to skip any trailing spaces at the end of the string. Then, I continued moving the pointer backward and incremented a counter until I encountered another space or reached the beginning of the string. This gives the length of the last word in O(1) space.

## Complexity
- **Time Complexity:** O(n) - In the worst case (a single long word with no spaces), we traverse the string of length `n` once.
- **Space Complexity:** O(1) - We only use a couple of integer variables, no extra arrays or strings are created.

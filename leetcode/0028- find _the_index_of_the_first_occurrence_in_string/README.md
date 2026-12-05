# 28. Find the Index of the First Occurrence in a String

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)

## Approach
I used a sliding window approach. Since I know the exact length of the `needle`, I can slide a window of that length across the `haystack`. 

For every starting position `i`, I check if the characters in the haystack match the characters in the needle one by one. If a mismatch occurs, I break early and slide the window one step to the right. If the inner loop completes fully (meaning `j` reached the length of the needle), I return the starting index `i`. If the loop finishes without a match, I return `-1`.

## Complexity
- **Time Complexity:** O((H - N) * N) - In the worst case (e.g., `haystack = "aaaaab"`, `needle = "aab"`), we compare up to `N` characters for every position in the `haystack`. (Note: Advanced algorithms like KMP can do this in O(H + N), but the built-in approach is fast enough for this problem).
- **Space Complexity:** O(1) - We only use a few integer variables for the pointers.

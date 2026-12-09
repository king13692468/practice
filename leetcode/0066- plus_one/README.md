# 66. Plus One

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/plus-one/)

## Approach
I simulated the process of adding 1 on paper. I looped through the array from right to left. 

For each digit:
- If the digit is less than 9, I simply increment it and return the array.
- If the digit is 9, it becomes 0, and I continue the loop to carry the 1 over to the next digit.

If the loop completes without returning, it means all the digits were 9 (e.g., `999`). In this case, I create a new array with a length one greater than the original, set the first element to 1, and leave the rest as 0.

## Complexity
- **Time Complexity:** O(n) - In the worst case (all 9s), we iterate through the entire array of length `n`.
- **Space Complexity:** O(n) - Only in the worst-case scenario (all 9s) do we allocate a new array. Otherwise, it's O(1).

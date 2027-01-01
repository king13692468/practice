# 118. Pascal's Triangle

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/pascals-triangle/)

## Approach
I built the triangle row by row. The first row is always `[1]`.

For each subsequent row:
- I start with `1`.
- For every middle position `j`, I add the two values from the previous row at positions `j - 1` and `j`.
- I finish the row with another `1`.

Each row is stored in a list, and all rows are collected in the final result list.

## Complexity
- **Time Complexity:** O(numRows²) - We generate all elements in the triangle, which totals `numRows * (numRows + 1) / 2` elements.
- **Space Complexity:** O(numRows²) - The output list itself stores all the generated numbers.

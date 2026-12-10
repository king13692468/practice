# 69. Sqrt(x)

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/sqrtx/)

## Approach
Since the problem forbids using built-in exponent functions, I used a Binary Search approach. 

The square root of a number `x` (where `x >= 2`) is always between `1` and `x / 2`. I set up two pointers, `left` and `right`, to search this range. To avoid integer overflow issues when calculating `mid * mid`, I used the division equivalent: `mid == x / mid`. 

If the middle number is too small, I move `left` up. If it's too big, I move `right` down. If there is no perfect integer square root, the loop will eventually end, and the `right` pointer will be pointing exactly at the rounded-down square root.

## Complexity
- **Time Complexity:** O(log x) - The search space is halved with each iteration.
- **Space Complexity:** O(1) - We only use a few integer variables.

# 70. Climbing Stairs

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/climbing-stairs/)

## Approach
This problem is essentially the Fibonacci sequence. To reach the `n`-th step, you must have come from either the `(n-1)`-th step (by taking 1 step) or the `(n-2)`-th step (by taking 2 steps). Therefore, the total number of ways is `ways(n) = ways(n-1) + ways(n-2)`.

Instead of using recursion which would take O(2^n) time due to repeated calculations, I used an iterative approach with two variables to keep track of the previous two answers. This brings the time down to O(n) and requires no extra space.

## Complexity
- **Time Complexity:** O(n) - We loop from 3 to `n` exactly once.
- **Space Complexity:** O(1) - We only use a few integer variables to store the previous two states.

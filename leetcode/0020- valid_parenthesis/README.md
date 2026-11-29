# 20. Valid Parentheses

**Difficulty:** Easy
**Link:** [LeetCode Problem](https://leetcode.com/problems/valid-parentheses/)

## Approach
I used a Stack to keep track of the brackets. As I loop through the string, whenever I see an opening bracket `(`, `{`, or `[`, I push its corresponding closing bracket `)`, `}`, or `]` onto the stack. 

When I encounter a closing bracket, I check the top of the stack. If the stack is empty or the top of the stack doesn't match the current closing bracket, the string is invalid. 

At the end, if the stack is completely empty, it means every opening bracket found its matching closing bracket in the correct order.

## Complexity
- **Time Complexity:** O(n) - We iterate through the string of length `n` exactly once. Stack push and pop operations take O(1) time.
- **Space Complexity:** O(n) - In the worst-case scenario (e.g., all opening brackets like `((((((`), the stack will hold `n` characters.

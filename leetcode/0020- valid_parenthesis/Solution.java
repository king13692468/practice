import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        // Go through each character in the string
        for (char c : s.toCharArray()) {
            // If it's an opening bracket, push the matching closing bracket onto the stack
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } 
            // If it's a closing bracket...
            else {
                // If the stack is empty, we have a closing bracket with no opening one (invalid)
                // Or, if the closing bracket doesn't match the top of the stack (invalid)
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }

        // If the stack is empty, every opening bracket was properly closed
        return stack.isEmpty();
    }
}

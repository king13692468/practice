class Solution {
    public int[] plusOne(int[] digits) {
        // Start from the rightmost digit and move left
        for (int i = digits.length - 1; i >= 0; i--) {
            // If the digit is 0-8, we just add 1 and we're done!
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            
            // If the digit is 9, it becomes 0, and the loop continues
            // to carry the 1 over to the next digit on the left.
            digits[i] = 0;
        }

        // If we get here, it means the array was full of 9s (like [9, 9])
        // We need a new array that is one size bigger.
        int[] newDigits = new int[digits.length + 1];
        newDigits[0] = 1; // The rest are automatically 0s in Java
        
        return newDigits;
    }
}

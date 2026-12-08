class Solution {
    public int lengthOfLastWord(String s) {
        int length = 0;
        int i = s.length() - 1;

        // Step 1: Skip the trailing spaces at the very end of the string
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // Step 2: Count the characters of the last word
        // Keep going until we hit a space or reach the start of the string
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }

        return length;
    }
}

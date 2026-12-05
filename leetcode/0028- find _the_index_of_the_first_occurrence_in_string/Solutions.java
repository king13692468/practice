class Solution {
    public int strStr(String haystack, String needle) {
        int hLen = haystack.length();
        int nLen = needle.length();

        // If the needle is longer than the haystack, it can't be inside it.
        if (nLen > hLen) return -1;

        // Slide a window of the needle's length across the haystack
        // We stop early enough so the window doesn't run off the end
        for (int i = 0; i <= hLen - nLen; i++) {
            int j = 0;
            
            // Check character by character inside the window
            while (j < nLen && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            
            // If j reaches the length of the needle, we found a full match!
            if (j == nLen) {
                return i;
            }
        }

        // If we finish the loop without returning, the needle isn't there
        return -1;
    }
}

class Solution {
    public int removeElement(int[] nums, int val) {
        // k acts as the "write" pointer for the next valid element
        int k = 0;

        // i acts as the "read" pointer scanning through the array
        for (int i = 0; i < nums.length; i++) {
            // If the current number is NOT the one we want to remove
            if (nums[i] != val) {
                // Keep it! Move it to the k-th position
                nums[k] = nums[i];
                // Move the write pointer to the next spot
                k++;
            }
        }

        // k is now the number of elements that are not equal to val
        return k;
    }
}

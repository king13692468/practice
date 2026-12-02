class Solution {
    public int removeDuplicates(int[] nums) {
        // If the array is empty, there are 0 unique elements
        if (nums.length == 0) return 0;

        // k represents the position where the next unique number should go.
        // The first element (index 0) is always unique, so we start k at 1.
        int k = 1;

        // Loop through the array starting from the second element
        for (int i = 1; i < nums.length; i++) {
            // If the current number is different from the last unique number we found...
            if (nums[i] != nums[k - 1]) {
                // Put this new unique number at the k-th position
                nums[k] = nums[i];
                // Move k forward for the next unique number
                k++;
            }
        }

        // k is now exactly the number of unique elements
        return k;
    }
}

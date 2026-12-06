class Solution {
    public int searchInsert(int[] nums, int target) {
        // Set up our binary search pointers
        int left = 0;
        int right = nums.length - 1;

        // Keep searching as long as the window is valid
        while (left <= right) {
            // Find the middle (this formula prevents integer overflow)
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid; // Found it!
            } else if (nums[mid] < target) {
                // Target is bigger, so ignore the left half
                left = mid + 1;
            } else {
                // Target is smaller, so ignore the right half
                right = mid - 1;
            }
        }

        // If we get here, the target wasn't found. 
        // The 'left' pointer is now exactly where the target should be inserted.
        return left;
    }
}

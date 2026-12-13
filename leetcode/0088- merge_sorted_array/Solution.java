class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // Set pointers at the end of the actual numbers and the end of the full array
        int p1 = m - 1;          // Last real element in nums1
        int p2 = n - 1;          // Last element in nums2
        int p = m + n - 1;       // Last empty slot in nums1

        // Keep going until we run out of numbers in nums2
        while (p2 >= 0) {
            // If nums1 still has numbers, and its number is bigger than nums2's...
            if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1]; // Move it to the back
                p1--;                 // Move the nums1 pointer left
            } else {
                // Otherwise, the nums2 number is bigger (or nums1 is empty)
                nums1[p] = nums2[p2]; // Move it to the back
                p2--;                 // Move the nums2 pointer left
            }
            p--; // Move the write pointer left
        }
    }
}

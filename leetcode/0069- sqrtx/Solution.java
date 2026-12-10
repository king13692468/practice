class Solution {
    public int mySqrt(int x) {
        // Base case: 0 and 1 are their own square roots
        if (x < 2) return x;

        int left = 1;
        int right = x / 2; // The square root of any number > 1 is at most half of it

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Instead of mid * mid == x (which can overflow), we use mid == x / mid
            if (mid == x / mid) {
                return mid;
            } else if (mid < x / mid) {
                // We need a bigger number
                left = mid + 1;
            } else {
                // We need a smaller number
                right = mid - 1;
            }
        }

        // When the loop breaks, 'right' will naturally point to the rounded-down answer
        return right;
    }
}

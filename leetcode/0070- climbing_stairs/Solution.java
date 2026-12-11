class Solution {
    public int climbStairs(int n) {
        // Base cases: if there are 1 or 2 steps, we just return n
        if (n <= 2) {
            return n;
        }

        // We start at step 1 and step 2
        int twoStepsBefore = 1; // Ways to reach step 1
        int oneStepBefore = 2;  // Ways to reach step 2
        int allWays = 0;

        // Build up the answer for step 3 all the way to step n
        for (int i = 3; i <= n; i++) {
            // The current step is the sum of the previous two
            allWays = oneStepBefore + twoStepsBefore;
            
            // Shift our variables forward for the next loop
            twoStepsBefore = oneStepBefore;
            oneStepBefore = allWays;
        }

        return allWays;
    }
}

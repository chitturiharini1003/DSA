class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n];
        long[] prefCost = new long[n];

        prefNums[0] = nums[0];
        prefCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefNums[i] = prefNums[i - 1] + nums[i];
            prefCost[i] = prefCost[i - 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long prevCost = i > 0 ? prefCost[i - 1] : 0;
            for (int j = i; j < n; j++) {
                long subCost = (prefNums[j] + k) * (prefCost[j] - prevCost);
                long shiftCost = k * (prefCost[n - 1] - prefCost[j]);
                best = Math.min(best, subCost + dp[j + 1] + shiftCost);
            }
            dp[i] = best;
        }

        return dp[0];
    }
}
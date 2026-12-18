class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        
        // 1-indexed prefix sums for nums and cost to avoid boundary checks
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        
        // dp[r] = minimum cost to partition the prefix nums[0..r-1]
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        
        long totalCost = prefCost[n];
        
        // r is the 1-indexed end of the current subarray
        for (int r = 1; r <= n; r++) {
            // l is the 1-indexed start of the current subarray
            for (int l = 1; l <= r; l++) {
                long subarrayCostSum = prefCost[r] - prefCost[l - 1];
                long remainingCostSum = totalCost - prefCost[l - 1];
                
                // Cost contribution of choosing subarray [l..r]
                long currentCost = prefNums[r] * subarrayCostSum + (long) k * remainingCostSum;
                
                if (dp[l - 1] != Long.MAX_VALUE) {
                    dp[r] = Math.min(dp[r], dp[l - 1] + currentCost);
                }
            }
        }
        
        return dp[n];
    }
}
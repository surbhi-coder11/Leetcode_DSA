class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        // suffixCost[x] = sum of cost[x .. n-1]
        long[] suffixCost = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffixCost[i] = suffixCost[i + 1] + cost[i];
        }

        // dp[i] = min cost to divide nums[i..n-1] assuming nums[i..] starts at subarray #1
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                long firstSubarrayCost = (prefNums[j + 1] + k) * (prefCost[j + 1] - prefCost[i]);
                long shiftedSuffixCost = dp[j + 1] + k * suffixCost[j + 1];
                dp[i] = Math.min(dp[i], firstSubarrayCost + shiftedSuffixCost);
            }
        }

        return dp[0];
    }
}
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
		
		// Step 1: Calculate prefix sums
		long[] prefixNums = new long[n + 1];
		long[] prefixCost = new long[n + 1];
		
		for(int i = 0; i < n; i++){
			prefixNums[i + 1] = prefixNums[i] + nums[i];
			prefixCost[i + 1] = prefixCost[i] + cost[i];
		}
		
		// Step 2: DP Array
		long[] dp = new long[n + 1];
		
		long INF = Long.MAX_VALUE / 2;
		
		for(int i = 1; i <= n; i++){
			dp[i] = INF;
		}
		
		// Step 3: Find minimum cost
		for(int i = 0; i < n; i++){
			for(int j = i; j < n; j++){
				// Sum of nums from index 0 to j
				long numsSum = prefixNums[j + 1];
				
				// Sum of cost from index i to j
				long costSum = prefixCost[j+1] - prefixCost[i];
				
				// Cost of the current subarray
				long currentCost = numsSum * costSum;
				
				// Additional cost if another subarray follows
				if(j < n - 1){
					currentCost += (long) k * (prefixCost[n] - prefixCost[j + 1]);
				}
				
				// Update minimum cost
				dp[j + 1] = Math.min(
					dp[j + 1],
					dp[i] + currentCost
				);
			}
		}
		
		// Step 4: Add the constant k contribution
		return dp[n] + (long) k * prefixCost[n];
    }
}
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // Step 1: Store prerequisites using bitmask
        int[] prerequisites = new int[n];
		
		for(int[] edge : edges){
			int u = edge[0];
			int v = edge[1];
			
			prerequisites[v] |= (1 << u);
		}
		
		// Step 2: Create DP Array
		int totalStates = 1 << n;
		
		int[] dp = new int[totalStates];
		
		// -1 means this state is not reachable
		java.util.Arrays.fill(dp, -1);
		
		// Initially, no nodes are processed
		dp[0] = 0;
		
		// Step 3: Process every possible mask
		for(int mask = 0; mask < totalStates; mask++){
			if(dp[mask] == -1){
				continue;
			}
			
			// Next position
			int position = Integer.bitCount(mask) + 1;
			
			// Step 4: Try selecting every unprocessed node
			for(int node = 0; node < n; node++){
				// Check whether node is already processed
				if((mask & (1 << node)) != 0){
					continue;
				}
				
				// Check whether all prerequisites are processed
				if((mask & prerequisites[node]) != prerequisites[node]){
					continue;
				}
				
				// Step 5: Create new state
				int newMask = mask | (1 << node);
				
				// Calculate profit
				int newProfit = dp[mask] + score[node] * position;
				
				// Update maximum profit
				dp[newMask] = Math.max(
					dp[newMask],
					newProfit
				);
			}
		}
		
		// Step 6: Return maximum profit
		return dp[totalStates - 1];
    }
}
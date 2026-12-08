class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
		long totalSum = 0;
		
		// Step 1: Calculate total sum
		for(int num : nums){
			totalSum += num;
		}
		
		long leftSum = 0;
		
		long minDifference = Integer.MAX_VALUE;
		int answerIndex = 0;
		
		// Step 2: Traverse every index
		for(int i = 0; i < n; i++){
			
			// Calculate left sum
			leftSum += nums[i];
			
			// Calculate left average
			long leftAverage = leftSum / (i + 1);
			
			// Calculate right sum
			long rightSum = Math.abs(totalSum - leftSum);
			
			// Calculate right average
			long rightAverage = 0;
			
			if(i != n - 1){
				rightAverage = rightSum / (n - i - 1);
			}
			
			// Calculate absolute difference
			long difference = Math.abs(leftAverage - rightAverage);
			
			// Update minimum difference
			if(difference < minDifference){
				minDifference = difference;
				answerIndex = i;
			}
		}
		
		return answerIndex;
    }
}
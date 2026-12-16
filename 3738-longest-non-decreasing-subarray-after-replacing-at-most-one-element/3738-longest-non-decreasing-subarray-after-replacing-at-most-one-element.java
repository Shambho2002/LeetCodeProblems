class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
		
		int[] left = new int[n];
		int[] right = new int[n];
		
		// Step 1: Calculate left lengths
		left[0] = 1;
		
		for(int i = 1; i < n; i++){
			if(nums[i] >= nums[i - 1]){
				left[i] = left[i - 1] + 1;
			}
			else{
				left[i] = 1;
			}
		}
		
		// Step 2: Calculate right lengths
		right[n - 1] = 1;
		
		for(int i = n - 2; i >= 0; i--){
			if(nums[i] <= nums[i + 1]){
				right[i] = right[i + 1] + 1;
			}
			else{
				right[i] = 1;
			}
		}
		
		// Step 3: Find the maximum without replacement
		int answer = 1;
		
		for(int ans : left){
			if(ans > answer){
				answer = ans;
			}
		}
		
		// Step 4: Try replacing each element 
		for(int i = 0; i < n; i++){
			
			// Single element array
			if(n == 1){
				break;
			}
			
			// Consider replacing the first element
			if(i == 0){
				answer = Math.max(answer, 1 + right[i + 1]);
			}
			
			// Consider replacing the last element
			else if(i == n - 1){
				answer = Math.max(answer, left[i - 1] + 1);
			}
			
			// Consider replacing a middle element
			else{
				// Extend only left side
                int leftLength = left[i - 1] + 1;
                answer = Math.max(answer, leftLength);

                // Extend only right side
                int rightLength = 1 + right[i + 1];
                answer = Math.max(answer, rightLength);

                // Connect both sides
                if(nums[i - 1] <= nums[i + 1]){

                    int length = left[i - 1] + 1 + right[i + 1];

                    answer = Math.max(answer, length);
				}
			}
		}
		
		return Math.min(answer, n);
    }
}
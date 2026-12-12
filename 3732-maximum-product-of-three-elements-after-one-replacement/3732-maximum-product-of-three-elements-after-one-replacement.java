class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
		
		Arrays.sort(nums); // It will sort the array and give O(N LOG N) time complexity
		
		long limit = 100000L;
		
		// Find maximum pair product
        long maxPair = Math.max(
            1L * nums[0] * nums[1],
            1L * nums[n - 2] * nums[n - 1]
        );

        // Find minimum pair product
        long minPair = Math.min(
            1L * nums[0] * nums[n - 1],
            Math.min(
                1L * nums[0] * nums[1],
                1L * nums[n - 2] * nums[n - 1]
            )
        );

        // Product using replacement
        long case1 = limit * maxPair;
        long case2 = -limit * minPair;

        // Product without using replacement
        long case3 = 1L * nums[n - 1] * nums[n - 2] * nums[n - 3];
        long case4 = 1L * nums[0] * nums[1] * nums[n - 1];

        return Math.max(
            Math.max(case1, case2),
            Math.max(case3, case4)
        );
    }
}
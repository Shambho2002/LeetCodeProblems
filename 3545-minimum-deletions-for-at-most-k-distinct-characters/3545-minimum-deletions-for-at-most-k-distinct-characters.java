class Solution {
    public int minDeletion(String s, int k) {
        int[] frequency = new int[26];
		
		// Step 1: Count character frequencies
		for(char ch : s.toCharArray()){
			frequency[ch - 'a']++;
		}
		
		// Step 2: Count distinct character
		int distinct = 0;
		
		for(int freq : frequency){
			if(freq > 0){
				distinct++;
			}
		}
		
		// Step 3: Check if deletion is required
		if(distinct <= k){
			return 0;
		}
		
		// Step 4: Sort frequency
		Arrays.sort(frequency);
		
		// Step 5: Calculate characters to remove
		int removeCount = distinct - k;
		
		int deletions = 0;
		
		// Step 6: Remove characters with smallest frequencies
		for(int i = 0; i < frequency.length && removeCount > 0; i++){
			if(frequency[i] > 0){
				deletions += frequency[i];
				removeCount--;
			}
		}
		
		return deletions;
    }
}
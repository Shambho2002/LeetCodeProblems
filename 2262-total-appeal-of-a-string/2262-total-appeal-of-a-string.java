class Solution {
    public long appealSum(String s) {
        int n = s.length();
		
		int[] lastSeen = new int[26];
		
		Arrays.fill(lastSeen, -1);
		
		long totalAppeal = 0;
		
		for(int i = 0; i < n; i++){
			
			char currentChar = s.charAt(i);
			
			int charIndex = currentChar - 'a';
			
			int previousIndex = lastSeen[charIndex];
			
			long contribution = (long)(i - previousIndex) * (n - i);
			
			totalAppeal += contribution;
			
			lastSeen[charIndex] = i;
		}
		
		return totalAppeal;
    }
}
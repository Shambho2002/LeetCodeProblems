class Solution {
    public int minimumBuckets(String hamsters) {
        char[] chArr = hamsters.toCharArray(); // Convert the string into a character array
		int buckets = 0;
		
		for(int i = 0; i < chArr.length; i++){
			char ch = chArr[i];
			if(ch == 'H'){
				// Check whether the hamster is already fed
				boolean leftBucket = i > 0 && chArr[i - 1] == 'B';
				boolean rightBucket = i < chArr.length - 1 && chArr[i + 1] == 'B';
				
				if(leftBucket || rightBucket){
					continue;
				}
				
				// Prefer placing bucket on the right
				if(i < chArr.length - 1 && chArr[i + 1] == '.'){
					chArr[i + 1] = 'B';
					buckets++;
				}
				else if(i > 0 && chArr[i - 1] == '.'){
					chArr[i - 1] = 'B';
					buckets++;
				}
				// No available position
				else{
					return -1;
				}
			}
		}
		
		return buckets;
    }
}
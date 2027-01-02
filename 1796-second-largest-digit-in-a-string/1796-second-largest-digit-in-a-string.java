class Solution {
    public int secondHighest(String s) {
        List<Integer> digits = new ArrayList<Integer>();
		
		for(char ch : s.toCharArray()){
			if(ch >= '0' && ch <= '9'){
				int digit = ch - '0';
				digits.add(digit);
			}
		}
		
		int highest = Integer.MIN_VALUE;
		int secondHighest = Integer.MIN_VALUE;
		
		for(int i = 0; i < digits.size(); i++){
			if(digits.get(i) > highest){
				secondHighest = highest;
				highest = digits.get(i);
			}
			else if(digits.get(i) > secondHighest && digits.get(i) != highest){
				secondHighest = digits.get(i);
			}
		}
		
		return secondHighest != Integer.MIN_VALUE ? secondHighest : -1;
    }
}
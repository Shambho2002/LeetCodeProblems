class Solution {
    public boolean areNumbersAscending(String s) {
        int previous = -1;
		int num = 0;
		boolean isNumber = false;
		
		for(int i = 0; i < s.length(); i++){
			if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){
				int digit = s.charAt(i) - '0';
				num = num * 10 + digit;
				isNumber = true;
			}
			else if(isNumber){
				if(num <= previous){
					return false;
				}
				
				previous = num;
				num = 0;
				isNumber = false;
			}
		}
		
		if(isNumber){
			if(num <= previous){
				return false;
			}
		}
		
		return true;
    }
}
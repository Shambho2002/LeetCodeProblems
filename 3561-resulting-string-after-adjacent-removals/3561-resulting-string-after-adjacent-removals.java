class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<Character>();
		
		for(char ch : s.toCharArray()){
			
			if(!stack.empty()){
				int difference = Math.abs(stack.peek() - ch);
				
				if(difference == 1 || difference == 25){
					stack.pop();
					continue;
				}
			}
			
			stack.push(ch);
		}
		
		StringBuffer result = new StringBuffer();
		while(!stack.empty()){
			char ch = stack.pop();
			result.append(ch);
		}
		
		return new String(result.reverse());
    }
}
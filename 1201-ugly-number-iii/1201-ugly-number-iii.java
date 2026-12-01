class Solution {
    private long GCD(long a, long b){
		while(b != 0){
			long remainder = a % b;
			a = b;
			b = remainder;
		}
		
		return a;
	}
	
	private long LCM(long a, long b){
		return (a / GCD(a, b)) * b;
	}
	private long countUglyNumbers(long x, long a, long b, long c){
		long ab = LCM(a, b);
		long ac = LCM(a, c);
		long bc = LCM(b, c);
		
		long abc = LCM(ab, c);
		
		long count = 0;
		
		// Count individual multiples
		count = count + (x / a);
		count = count + (x / b);
		count = count + (x / c);
		
		// Remove duplicate multiples
		count = count - (x / ab);
		count = count - (x / ac);
		count = count - (x / bc);
		
		// Add back common multiples counted three times
		count = count + (x / abc);
		
		return count;
	}
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
		long high = 2_000_000_000L;
		
		while(low < high){
			long mid = low + (high - low) / 2;
			
			long count = countUglyNumbers(mid, a, b, c);
			
			if(count >= n){
				high = mid;
			}
			else{
				low = mid + 1;
			}
		}
		
		return (int) low;
    }
}
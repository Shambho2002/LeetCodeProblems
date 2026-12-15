class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> result = new ArrayList<>();
		
		int m = land.length;
		int n = land[0].length;
		
		for(int i = 0; i < m; i++){ // row
			for(int j = 0; j < n; j++){ // column
				if(land[i][j] == 1){
					// This is the top-left corner
					int r1 = i;
					int c1 = j;
					
					// Find the bottom-right corner
					int r2 = i;
					int c2 = j;
					
					// Find the last column of this group
					while(c2 + 1 < n && land[r1][c2+1] == 1){
						c2++;
					}
					
					// Find the last row of this group
					while(r2 + 1 < m && land[r2+1][c1] == 1){
						r2++;
					}
					
					// Store the four coordinates
					result.add(new int[]{r1, c1, r2, c2});
					
					// Mark the entire group as processed
					for(int x = r1; x <= r2; x++){
						for(int y = c1; y <= c2; y++){
							land[x][y] = 0;
						}
					}
				}
			}
		}
		
		return result.toArray(new int[result.size()][]);
    }
}
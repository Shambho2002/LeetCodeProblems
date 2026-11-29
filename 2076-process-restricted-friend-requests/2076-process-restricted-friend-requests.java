class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u, parent);
            int rootV = find(v, parent);

            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canMerge = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int x = restriction[0];
                int y = restriction[1];

                int rootX = find(x, parent);
                int rootY = find(y, parent);

                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {

                    canMerge = false;
                    break;
                }
            }

            // Merge only after checking all restrictions
            if (canMerge) {
                union(rootU, rootV, parent);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private int find(int x, int[] parent){
		if(parent[x] == x){
			return x;
		}
		
		parent[x] = find(parent[x], parent);
		
		return parent[x];
	}

    private void union(int rootU, int rootV, int[] parent){
		parent[rootV] = rootU;
	}
}
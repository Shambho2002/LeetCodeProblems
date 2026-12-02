class Solution {
    static int[] parent;

    private int find(int x){
		if(parent[x] != x){
			parent[x] = find(parent[x]);
		}
		
		return parent[x];
	}
	
	private void union(int a, int b){
		int rootA = find(a);
		int rootB = find(b);
		
		if(rootA != rootB){
			parent[rootA] = rootB;
		}
	}

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
		
		// Step 1: Initialize DSU
		parent = new int[n];
		
		for(int i = 0; i < n; i++){
			parent[i] = i;
		}
		
		// Step 2: Connect all allowed index pairs
		for(List<Integer> pair : pairs){
			int a = pair.get(0);
			int b = pair.get(1);
			
			union(a, b);
		}
		
		// Step 3: Group characters by their root
		Map<Integer, List<Character>> map = new HashMap<>();
		
		for(int i = 0; i < n; i++){
			int root = find(i);
			map.putIfAbsent(root, new ArrayList<>());
			map.get(root).add(s.charAt(i));
		}
		
		// Step 4: Sort characters in each component
		for(List<Character> chars : map.values()){
			Collections.sort(chars);
		}
		
		// Step 5: Reconstruct the smallest string
		Map<Integer, Integer> indexMap = new HashMap<>();
		
		char[] result = new char[n];
		
		for(int i = 0; i < n; i++){
			int root = find(i);
			int index = indexMap.getOrDefault(root, 0);
			result[i] = map.get(root).get(index);
			indexMap.put(root, index + 1);
		}
		
		return new String(result);
    }
}
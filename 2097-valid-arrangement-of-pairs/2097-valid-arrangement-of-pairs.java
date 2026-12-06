class Solution {
    static Map<Integer, List<Integer>> graph = new HashMap<>();
    static List<Integer> result = new ArrayList<>();
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        // Step 1: Build directed graph
        for (int[] pair : pairs) {

            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new ArrayList<>()).add(end);

            outdegree.put(start, outdegree.getOrDefault(start, 0) + 1);
            indegree.put(end, indegree.getOrDefault(end, 0) + 1);
        }

        // Step 2: Find starting node
        int startNode = pairs[0][0];

        for (int node : graph.keySet()) {

            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        // Step 3: Perform DFS
        dfs(startNode);

        // Step 4: Reverse result
        Collections.reverse(result);

        // Step 5: Convert consecutive nodes into pairs
        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            answer[i][0] = result.get(i);
            answer[i][1] = result.get(i + 1);
        }

        return answer;
    }
    // Hierholzer's DFS
    private static void dfs(int node) {

        while (graph.containsKey(node) && !graph.get(node).isEmpty()) {

            int nextNode = graph.get(node).remove(graph.get(node).size() - 1);

            dfs(nextNode);
        }

        result.add(node);
    }
}
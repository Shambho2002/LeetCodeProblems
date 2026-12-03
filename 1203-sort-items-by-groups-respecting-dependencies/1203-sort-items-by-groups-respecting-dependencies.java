class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: Assign unique groups to ungrouped items
        int groupCount = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        // Step 2: Create adjacency lists
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Step 3: Create indegree arrays
        int[] groupIndegree = new int[groupCount];

        // Prevent duplicate group dependencies
        Set<Long> seenGroupEdges = new HashSet<>();

        // Step 4: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency: prev -> i
                itemGraph.get(prev).add(i);

                int from = group[prev];
                int to = group[i];

                // Group dependency only when groups differ
                if (from != to) {

                    long key = (long) from * groupCount + to;

                    if (seenGroupEdges.add(key)) {
                        groupGraph.get(from).add(to);
                        groupIndegree[to]++;
                    }
                }
            }
        }

        // Step 5: Store items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Step 6: Topological sort of groups
        List<Integer> sortedGroups =
                topologicalSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != groupCount) {
            return new int[0];
        }

        // Step 7: Topological sort items inside each group
        List<Integer> result = new ArrayList<>();

        for (int g : sortedGroups) {

            List<Integer> items = groupItems.get(g);

            Map<Integer, Integer> itemIndegree = new HashMap<>();

            // Initialize indegree
            for (int item : items) {
                itemIndegree.put(item, 0);
            }

            // Calculate internal group indegree
            for (int item : items) {

                for (int next : itemGraph.get(item)) {

                    if (group[next] == g) {
                        itemIndegree.put(
                            next, itemIndegree.get(next) + 1
                        );
                    }
                }
            }

            // BFS using Kahn's Algorithm
            Queue<Integer> queue = new LinkedList<>();

            for (int item : items) {
                if (itemIndegree.get(item) == 0) {
                    queue.offer(item);
                }
            }

            int count = 0;

            while (!queue.isEmpty()) {

                int current = queue.poll();

                result.add(current);
                count++;

                for (int next : itemGraph.get(current)) {

                    if (group[next] == g) {

                        itemIndegree.put(
                            next, itemIndegree.get(next) - 1
                        );

                        if (itemIndegree.get(next) == 0) {
                            queue.offer(next);
                        }
                    }
                }
            }

            // Check for cycle inside this group
            if (count != items.size()) {
                return new int[0];
            }
        }

        // Step 8: Convert ArrayList into int[]
        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }

    // Kahn's Algorithm
    private List<Integer> topologicalSort(
            List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        // Find nodes with indegree 0
        for (int i = 0; i < indegree.length; i++) {

            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int current = queue.poll();

            order.add(current);

            for (int next : graph.get(current)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}
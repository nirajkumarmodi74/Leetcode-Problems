class Solution {
    public int[] sortItems(int n, int m, int[] group,List<List<Integer>> beforeItems) {
        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        // Create graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        // Indegree arrays
        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];
        // Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[prev] == group[i]) {
                    // Same group: item dependency
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    // Different groups: group dependency
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        // Topological sort of groups
        List<Integer> sortedGroups = topologicalSort(groupGraph, groupIndegree);
        if (sortedGroups.size() != m) {
            return new int[0];
        }
        // Topological sort of items
        List<Integer> sortedItems = topologicalSort(itemGraph, itemIndegree);
        if (sortedItems.size() != n) {
            return new int[0];
        }
        // Group items according to sorted group order
        List<List<Integer>> groupedItems = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }
        // Build final answer
        int[] result = new int[n];
        int index = 0;
        for (int g : sortedGroups) {
            for (int item : groupedItems.get(g)) {
                result[index++] = item;
            }
        }
        return result;
    }
    // Kahn's BFS Topological Sort
    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);
            for (int neighbor : graph.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        return result;
    }
}

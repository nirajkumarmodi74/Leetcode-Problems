class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        for (int[] pair : pairs) {
            int from = pair[0];
            int to = pair[1];
            adj.computeIfAbsent(from, k -> new ArrayDeque<>()).push(to);
            out.merge(from, 1, Integer::sum);
            in.merge(to, 1, Integer::sum);
        }
        int start = pairs[0][0];
        for (int vertex : adj.keySet()) {
            if (out.getOrDefault(vertex, 0) - in.getOrDefault(vertex, 0) == 1) {
                start = vertex;
                break;
            }
        }
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> neighbors = adj.get(u);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                path.add(stack.pop());
            }
        }
        Collections.reverse(path);
        int[][] res = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            res[i][0] = path.get(i);
            res[i][1] = path.get(i + 1);
        }
        return res;
    }
}
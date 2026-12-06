
class Solution {
    public int[][] validArrangement(int[][] pairs) {

        // Step 1: Coordinate compression
        Map<Integer, Integer> id = new HashMap<>();
        List<Integer> values = new ArrayList<>();

        for (int[] edge : pairs) {
            for (int node : edge) {
                if (!id.containsKey(node)) {
                    id.put(node, values.size());
                    values.add(node);
                }
            }
        }

        int n = values.size();

        // Step 2: Build adjacency list
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[n];
        int[] outdegree = new int[n];

        for (int[] edge : pairs) {
            int u = id.get(edge[0]);
            int v = id.get(edge[1]);

            adj.get(u).add(v);

            outdegree[u]++;
            indegree[v]++;
        }

        // Step 3: Find starting node
        int startNode = id.get(pairs[0][0]);

        for (int i = 0; i < n; i++) {
            if (outdegree[i] - indegree[i] == 1) {
                startNode = i;
                break;
            }
        }

        // Step 4: Hierholzer's Algorithm
        Stack<Integer> stack = new Stack<>();
        List<Integer> eulerPath = new ArrayList<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();

            if (!adj.get(curr).isEmpty()) {
                int neighbor = adj.get(curr).remove(
                    adj.get(curr).size() - 1
                );

                stack.push(neighbor);
            } else {
                eulerPath.add(stack.pop());
            }
        }

        // Step 5: Reverse Euler path
        Collections.reverse(eulerPath);

        // Step 6: Convert compressed IDs to original values
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = values.get(eulerPath.get(i));
            result[i][1] = values.get(eulerPath.get(i + 1));
        }

        return result;
    }
}

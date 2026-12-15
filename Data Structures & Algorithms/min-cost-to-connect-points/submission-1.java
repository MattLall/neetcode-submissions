class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < n; i++) {
            adj.put(i, new ArrayList<>());
            for (int j = i + 1; j < n; j++) {
                adj.get(i).add(j);
            }
        }

        Set<Integer> visited = new HashSet<>();
        PriorityQueue<int[]> frontier = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        frontier.offer(new int[] {0, 0});
        int totalCost = 0;
        while (visited.size() < n) {
            int[] pair = frontier.poll();
            totalCost += pair[0];
            visited.add(pair[1]);
            int x = points[pair[1]][0];
            int y = points[pair[1]][1];

            for (int i : adj.get(pair[1])) {
                if (!visited.contains(i)) {
                    int ix=points[i][0];
                    int iy=points[i][1];
                    int cost = Math.abs(x-ix)+Math.abs(y-iy);
                    frontier.offer(new int[]{cost,i});
                }
            }
        }
        return totalCost;
    }
}

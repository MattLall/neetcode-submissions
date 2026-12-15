class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for (int i = 0; i < n; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int[] f : flights) {
            adj.get(f[0]).add(new int[] {f[1], f[2]});
        }

        Deque<int[]> q = new ArrayDeque<>();
        q.offerLast(new int[] {src, 0, 0});

        while (!q.isEmpty()) {
            int[] curr = q.pollFirst();
            int airp = curr[0];
            int stops = curr[1];
            int cost = curr[2];
            if (airp == dst) {
                return cost;
            }
            if (stops > k) {
                continue;
            }
            stops++;
            for (int[] f : adj.get(airp)) {
                q.offerLast(new int[] {f[0], stops, cost + f[1]});
            }
        }

        return -1;
    }
}

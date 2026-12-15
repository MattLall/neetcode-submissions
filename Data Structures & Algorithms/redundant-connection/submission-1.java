class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        int n = edges.length;
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
        }

        for (int x = n - 1; x >= 0; x--) {
            int[] e = edges[x];
            List<Integer> list = adj.get(e[0]);
            // if (list.size() == 1) {
            //     continue;
            // }
            list.remove(Integer.valueOf(e[1]));
            if (checkGraph(adj)) {
                return e;
            }
            list.add(e[1]);
        }

        return new int[2];
    }

    public boolean checkGraph(List<List<Integer>> adj) {
        Set<Integer> visited = new HashSet<>();
        Deque<Integer> q = new ArrayDeque<>();
        q.offerLast(1);
        while (!q.isEmpty()) {
            int node = q.pollFirst();
            if (visited.contains(node)) {
                return false;
            }
            visited.add(node);
            for (int i : adj.get(node)) {
                q.offerLast(i);
            }
        }
        return visited.size() == adj.size()-1;
    }
}

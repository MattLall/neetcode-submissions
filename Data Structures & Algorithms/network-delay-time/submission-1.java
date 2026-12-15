class Solution {
    Set<Integer> visited;
    int minTime = Integer.MAX_VALUE;
    Map<Integer, List<int[]>> adj = new HashMap<>();
    public int networkDelayTime(int[][] times, int n, int k) {
        visited=new HashSet<>();
        // n = number of nodes
        // k = source node
        // times = travel time
        for (int i = 1; i <= n; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int[] t : times) {
            adj.get(t[0]).add(new int[] {t[1], t[2]});
        }
        visited.add(k);
        dfs(k,0,n);
        return minTime==Integer.MAX_VALUE ? -1 : minTime;
    }

    public void dfs(int node, int time,int n) {
        if(visited.size()==n){
            minTime=Math.min(minTime,time);
            return;
        }

        for (int[] i : adj.get(node)) {
            if(!visited.contains(i[0])){
                visited.add(i[0]);
                time+=i[1];
                if(time<minTime){

                dfs(i[0],time,n);
                }
                visited.remove(i[0]);
                time-=i[1];
            }
        }
    }
}

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[] res = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            PriorityQueue<int[]> minHeap =
                new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
                for(int[] cur : intervals){
                    if(cur[0]<=queries[i]){
                        minHeap.offer(new int[]{cur[1],1+(cur[1]-cur[0])});
                    }
                }
                int out = Integer.MAX_VALUE;
                while(!minHeap.isEmpty()){
                    int[] cur = minHeap.poll();
                    if(cur[0]>=queries[i]){
                        out=Math.min(out,cur[1]);
                    }
                }
                res[i]= out==Integer.MAX_VALUE ? -1 : out;
        }

        return res;
    }
}

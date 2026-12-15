class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(new EucComp());
        for (int[] point : points) {
            heap.offer(point);
            // System.out.println(heap);
        while(heap.size()>k){
            heap.poll();
        }
        }
// k=heap.size();
        int[][] out = new int[k][2];
        for(int i = 0;i<k;i++){
            out[i]=heap.poll();
        }

        return out;

    }

    class EucComp implements Comparator<int[]> {
        public int compare(int[] obj1, int[] obj2) {
            double d1 = Math.sqrt((Math.pow(obj1[0] - obj1[1], 2)));
            double d2 = Math.sqrt((Math.pow(obj2[0] - obj2[1], 2)));
            return Double.compare(d1, d2);
        }
    }
}
class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Character> heap = new PriortyQueue<>();
        int count =0;
        for(char t : tasks){
            while(heap.contains(t)){
                heap.offer('i');
                count++;
                if(heap.size()>n){
                    heap.poll();
                }
            }
        }
    }
}

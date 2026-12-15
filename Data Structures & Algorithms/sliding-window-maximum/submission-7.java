class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> list = new ArrayList<>();
        int l = 0;

        for (int r = 0; r < nums.length; r++) {
            sortQueue(q, nums[r]);
                // System.out.println(r);
            if (r - l == k-1) {
                list.add(q.element());
                if(q.element()==nums[l]){
                    q.remove();
                }
                l++;
            }
        }

        int[] out = new int[list.size()];
        for(int i =0;i<list.size();i++){
            out[i]=list.get(i);
        }
        System.out.println(out.length);
        return out;
    }

    public Queue<Integer> sortQueue(Queue<Integer> q, int newVal) {
        // System.out.println("Adding "+newVal);
        // System.out.println(q.toString());
        while(!q.isEmpty() && q.element()<newVal){
            // System.out.println("Removing " + q.element());
            q.remove();
        }
        q.add(newVal);
        return q;
    }
}

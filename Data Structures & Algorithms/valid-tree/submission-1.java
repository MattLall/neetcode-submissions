class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer,List<Integer>> map = new HashMap<>();
        Deque<Integer> queue = new ArrayDeque<>();

        for(int[] i : edges){
            int parent= i[0];
            int child = i[1];
            
            if(map.containsKey(parent)){
                map.get(parent).add(child);    
            }else{
                List<Integer> list = new ArrayList<>();
                list.add(child);
                map.put(parent,list);
            }
            if(!map.containsKey(child)){
                map.put(child,new ArrayList<>());
            }

        }
        Set<Integer> set = new HashSet<>();
        queue.offerLast(0);
        while(!queue.isEmpty()){
            int node = queue.removeFirst();
            if(set.contains(node)){
                return false;
            }
            set.add(node);

            map.get(node).stream().forEach(queue::offerLast);
            System.out.println(queue);
        }

        return set.size()==map.size();
    }
}

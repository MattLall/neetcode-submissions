class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> map = new HashMap<>();
        for (List<String> l : tickets) {
            String key = l.get(0);
            String val = l.get(1);
            if (!map.containsKey(key)) {
                map.put(key, new PriorityQueue<>());
            } 
            
            map.get(key).offer(val);
            
        }

        List<String> out = new ArrayList<>();
        String cur = "JFK";
        out.add(cur);
        while(map.get(cur)!=null && !map.get(cur).isEmpty()){
            cur=map.get(cur).poll();
            out.add(cur);
        }
        return out;

    }
}

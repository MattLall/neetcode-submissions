class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, String> map = new HashMap<>();
        for (List<String> l : tickets) {
            String key = l.get(0);
            String val = l.get(1);
            if (!map.containsKey(key)) {
                map.put(key, val);
            } else {
                if(map.get(key).compareTo(val)<0){
                    map.replace(key,val);
                }
            }
        }

        for(Map.Entry e : map.entrySet()){
            System.out.println(e.getKey() + " " + e.getValue());
        }

        return tickets.get(0);
    }
}

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        int[] cur = null;
        for(int[] i : intervals){
            if(cur==null){
                cur=i;
                continue;
            }

            if(cur[1]<=i[0]){
                res.add(cur);
                cur=i;
            }else{
                int curDist = cur[1]-cur[0];
                int iDist = i[1]-i[0];
                if(curDist>iDist){
                    res.add(i);
                }else{
                    res.add(cur);
                }
                cur=null;
            }
        }
        if(cur!=null){
            res.add(cur);
        }

        return intervals.length-res.size();
    }
}

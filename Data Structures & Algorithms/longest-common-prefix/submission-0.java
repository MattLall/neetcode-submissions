class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder res = new StringBuilder("");
        int length = Integer.MAX_VALUE;
        for(String s : strs){
            length = Math.min(length,s.length());
        }

        for(int i = 0;i<length;i++){
            char curr = strs[0].charAt(i);
            for(int j = 1;j<strs.length;j++){
                if(curr!=strs[j].charAt(i)){
                    return res.toString();
                }
            }
            res.append(curr);
        }

        return res.toString();
        

    }
}
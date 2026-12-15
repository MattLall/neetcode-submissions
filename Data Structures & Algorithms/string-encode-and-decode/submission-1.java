class Solution {

    public String encode(List<String> strs) {
        if(strs==null || strs.size()==0){
            return "";
        }

        String output="";

        for(String s : strs){
            output+=String.format("%d#%s",s.length(),s);
        }
        return output;
    }

    public List<String> decode(String str) {
        List<String> output = new ArrayList<String>();
        int pointer =0;
        int curr = 0;

                // System.out.println(str);
        while(pointer<=str.length()){
            if(str.charAt(pointer)=='#'){
                // System.out.println(str.substring(curr,pointer));
                int nextLength = Integer.parseInt(str.substring(curr,pointer));
                String nextStr = str.substring(pointer+1,curr+2+nextLength);
                output.add(nextStr);
                pointer+=nextLength+1;
                curr=pointer;
            }else{
                pointer++;
            }
        }
        return output;
    }
}

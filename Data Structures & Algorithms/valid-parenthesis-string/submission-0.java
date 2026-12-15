class Solution {
    public boolean checkValidString(String s) {


        Deque<Character> open = new ArrayDeque<>();
        Deque<Character> stars = new ArrayDeque<>();

        for(char c : s.toCharArray()){
            if(c=='('){
                open.offerFirst(c);
                continue;
            }
            if(c=='*'){
                stars.offerFirst(c);
                continue;
            }

            if(!open.isEmpty()){
                open.pollFirst();
            }else if(!stars.isEmpty()){
                stars.pollFirst();
            }else{
                return false;
            }

        }
        if(!open.isEmpty() && stars.size()<open.size()){
                return false;
            
        }
        return true;
    }
}

class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while (!set.contains(n)) {
            if(n==1){
                return true;
            }
            set.add(n);
            String s = Integer.toString(n);
            int sum = 0;
            for (char c : s.toCharArray()) {
                
                double x = Math.pow(Integer.parseInt(String.valueOf(c)), 2);
                sum += x;
            }
            n=sum;
        }

        return false;
    }
}

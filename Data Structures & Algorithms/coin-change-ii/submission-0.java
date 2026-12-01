class Solution {
    Map<String,Integer> memo = new HashMap<>();
    public int change(int amount, int[] coins) {
        return dfs(amount,0,coins,0);
    }

    public int dfs(int amount,int total, int[] coins,int i){
        String key = total+"-"+i;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        if(total==amount){
            return 1;
        }
        if(total>amount){
            return 0;
        }
        int count=0;
        for(int x=i;x<coins.length;x++){
            count+=dfs(amount,total+coins[x],coins,x);
        }
        memo.put(key,count);
        return memo.get(key);
    }
}

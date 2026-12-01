class Solution {
    Map<String,Integer> memo = new HashMap<>();
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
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
        int res=0;
        for(int x=i;x<coins.length;x++){
            res+=dfs(amount,total+coins[x],coins,x);
        }
        memo.put(key,res);
        return memo.get(key);
    }
}

class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int n = coins.length;
        int[] memo = new int[amount + 1];
        memo[0] = 1;
        for (int i = n - 1; i >= 0; i--) {
            int c = coins[i];
            int[] nextMemo = new int[amount+1];
            nextMemo[0]=1;
            for(int a = 0;a<amount+1;a++){
                nextMemo[a]=memo[a];
                if(a-c>=0){
                    nextMemo[a]+=nextMemo[a-c];
                }
                
            }
            memo=nextMemo;
        }
        return memo[amount];
    }
}

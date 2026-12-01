class Solution {
    
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int[][] memo = new int[coins.length+1][amount+1];
        for(int[] m : memo){
            Arrays.fill(m,-1);
        }
        return dfs(amount, coins, 0,memo);
    }

    public int dfs(int amount, int[] coins, int i,int[][] memo) {
        
        if (memo[i][amount]!=-1) {
            return memo[i][amount];
        }
        if (amount == 0) {
            return 1;
        }
        if (amount < 0 || i >= coins.length) {
            return 0;
        }
        int res = 0;
        if (coins[i] <= amount) {
            res = dfs(amount, coins, i + 1,memo);
            res += dfs(amount - coins[i], coins, i,memo);
        }

        
        return memo[i][amount]=res;
    }
}

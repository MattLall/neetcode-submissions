class Solution {
    int minSize = Integer.MAX_VALUE;
    public int coinChange(int[] coins, int amount) {
        if(amount==0){
            return 0;
        }
        for (int i = 0; i < coins.length; i++) {
            if (coins[i] <= amount) {
                dfs(coins, new ArrayList<>(), amount, i);
            }
        }
        return minSize == Integer.MAX_VALUE ? -1 : minSize;
    }

    public void dfs(int[] coins, List<Integer> used, int target, int i) {
        if (i > coins.length) {
            return;
        }



        if (target==0) {
            minSize = Math.min(used.size(), minSize);
            return;
        }
        for (int x = 0; x < coins.length; x++) {
            if (coins[x] <= target) {
                used.add(coins[x]);
                dfs(coins, used, target-coins[x], x);
                used.remove(used.size() - 1);
            }
        }
    }
}

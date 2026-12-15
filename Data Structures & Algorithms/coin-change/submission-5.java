class Solution {
    int minSize = Integer.MAX_VALUE;
    Map<Integer, Integer> minMap;
    public int coinChange(int[] coins, int amount) {
        minMap = new HashMap<>();
        if (amount == 0) {
            return 0;
        }
        for (int i = 0; i < coins.length; i++) {
            if (coins[i] <= amount) {
                minSize = Math.min(minSize, dfs(coins, amount, i));
            }
        }
        return minSize == Integer.MAX_VALUE ? -1 : minSize;
    }

    public int dfs(int[] coins, int target, int i) {
        
        // target -= coins[i];

        if (minMap.containsKey(target)) {
            return minMap.get(target);
        }

        if (target == 0) {
            return 0;
        }
        int min = Integer.MAX_VALUE;
        for (int x = 0; x < coins.length; x++) {
            if (coins[x] <= target) {
                min = Math.min(min, 1 + dfs(coins, target-coins[x], x));
            }
        }
        if (min <= 0) {
            return -1;
        }
        minMap.put(target, min);
        return min;
    }
}

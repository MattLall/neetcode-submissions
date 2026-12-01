class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int n = coins.length;
        int[][] memo = new int[n + 1][amount + 1];
        for (int[] m : memo) {
            m[0] = 1;
        }
        for (int i = n-1; i >= 0; i--) {
            int c = coins[i];
            for (int a = 0; a < amount + 1; a++) {
                if (a >= c) {
                    int skip = memo[i + 1][a];
                    int use = memo[i][a - c];
                    memo[i][a] = skip + use;
                }
            }
        }
        return memo[0][amount];
    }
}

class Solution {
    int[][] memo;
    public int maxProfit(int[] prices) {
        memo = new int[prices.length][2];
        for (int[] i : memo) {
            Arrays.fill(i, -1);
        }
        return rec(prices, 0, false);
    }

    private int rec(int[] prices, int i, boolean bought) {
        if (i == prices.length) {
            return 0;
        }
        int memoCell = bought ? 0 : 1;
        if (memo[i][memoCell] != -1) {
            return memo[i][memoCell];
        }

        int res = rec(prices, i + 1, bought);
        if (bought) {
            res = Math.max(res, prices[i] + rec(prices, i + 1, false));
        } else {
            res = Math.max(res, -prices[i] + rec(prices, i + 1, true));
        }

        return memo[i][memoCell] = res;
    }
}
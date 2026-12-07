class Solution {
    int[][] memo;
    public int maxCoins(int[] nums) {
        int n = nums.length;
        memo = new int[n + 2][n + 2];
        int[] newNums = new int[n + 2];
        newNums[0] = 1;
        newNums[n + 1] = 1;
        for (int i = 1; i <= n; i++) {
            newNums[i] = nums[i - 1];
        }
        for (int[] m : memo) {
            Arrays.fill(m, -1);
        }
        return burst(newNums, 1, newNums.length - 2);
    }

    public int burst(int[] nums, int l, int r) {
        if (l > r) {
            return 0;
        }
        if (memo[l][r] != -1) {
            return memo[l][r];
        }
        memo[l][r]=0;
        for (int i = l; i <= r; i++) {
            int val = nums[l - 1] * nums[i] * nums[r + 1];
            val += burst(nums, l, i - 1) + burst(nums, i + 1, r);
            memo[l][r] = Math.max(memo[l][r], val);
        }
        return memo[l][r];
    }
}

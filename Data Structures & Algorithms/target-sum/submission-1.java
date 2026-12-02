class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        HashMap<Integer, Integer>[] memo = new HashMap[n + 1];
        for (int i = 0; i <= n; i++) {
            memo[i] = new HashMap<>();
        }
        memo[0].put(0, 1);

        for (int i = 0; i < n; i++) {
            for (Map.Entry<Integer, Integer> entry : memo[i].entrySet()) {
                int total = entry.getKey();
                int count = entry.getValue();
                memo[i + 1].put(total + nums[i], memo[i + 1].getOrDefault(total + nums[i], 0) + count);

                memo[i+1].put(total-nums[i],memo[i+1].getOrDefault(total-nums[i],0)+count);
            }
        }

        return memo[n].getOrDefault(target,0);
    }
}

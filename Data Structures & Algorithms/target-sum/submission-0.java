class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        Map<String, Integer> memo = new HashMap<>();
        return dfs(nums, target, 0, memo);
    }

    public int dfs(int[] nums, int target, int i, Map<String, Integer> memo) {
        String key = i + "-" + target;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        if (target == 0 && i == nums.length) {
            return 1;
        }

        if (i >= nums.length) {
            return 0;
        }

        int res =
            dfs(nums, target + nums[i], i + 1, memo) + dfs(nums, target - nums[i], i + 1, memo);
        memo.put(key, res);
        return res;
    }
}

class Solution {
    int count = 0;
    public int subarraySum(int[] nums, int k) {
        for (int i = 0; i < nums.length; i++) {
            check(nums, i, 1, k);
        }
        return count;
    }

    private void check(int[] nums, int i, int length, int k) {
        if (i + length > nums.length) {
            return;
        }
        int sum = 0;
        for (int x = i; x < i + length; x++) {
            sum += nums[x];
        }
        if (sum == k) {
            count++;
        }
        check(nums, i, length + 1, k);
    }
}
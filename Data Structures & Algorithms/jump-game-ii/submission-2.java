class Solution {
    public int jump(int[] nums) {
        if(nums.length<=1){
            return 0;
        }
        return jumpCount(nums,0);
    }

    public int jumpCount(int[] nums, int i) {
        if (i >= nums.length - 1) {
            return 1;
        }

        int count = Integer.MAX_VALUE;
        for (int x = i + 1; x <= nums[i];x++) {
            count = Math.min(count, jumpCount(nums, x));
        }

        return count==Integer.MAX_VALUE ? 1 : count + 1;
    }
}

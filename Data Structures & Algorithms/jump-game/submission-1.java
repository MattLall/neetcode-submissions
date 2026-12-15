class Solution {
    public boolean canJump(int[] nums) {
        return jump(nums,0);
    }

    public boolean jump(int[] nums,int i){
        if(i==nums.length-1){
            return true;
        }
        if(i>=nums.length||nums[i]==0){
            return false;
        }
        return jump(nums,i+nums[i]);
    }
}

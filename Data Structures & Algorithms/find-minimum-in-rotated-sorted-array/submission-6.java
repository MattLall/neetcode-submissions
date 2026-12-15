class Solution {
    public int findMin(int[] nums) {

        int length = nums.length;
        
        if(nums[0]<=nums[length-1]){
            return nums[0];
        }
        

        int l = 0, r = length-1;
        while(l<=r){
            int m=l+(r-l)/2;
            System.out.println(nums[m]);
            if(nums[m]<=nums[l] && nums[m]<=nums[r]){
                return nums[m];
            }
            if(nums[m]<nums[l]){
                r=m-1;
            }else{
                l=m+1;
            }
        }

        System.out.println(nums[r]);
        return nums[l];
        
        
    }
}

class Solution {
    public int search(int[] nums, int target) {
        
        int l = 0, r = nums.length-1;
        while(l<=r){
            int m = l+ (r-l)/2;
            System.out.println(l+" "+m+" "+r);
            if(nums[m]==target){
                System.out.println("hmm");
                return m;
            }
            if(nums[l]==target){
                System.out.println("hmm");
                return l;
            }
            if(nums[r]==target){
                System.out.println("hmm");
                return r;
            }
            if(nums[l]<nums[r]){
                System.out.println("HELP");

                return binarySearch(Arrays.copyOfRange(nums,l,r+1),target,l);
            }

            if(nums[m]>=nums[l]){
                System.out.println("left: "+nums[l]+" "+nums[m]+" "+nums[r]);

                if(nums[m]>=target && nums[l]<=target){
                    //target would be in left section
                    System.out.println("Number should be between indexes: "+l + " " + m);
                    return binarySearch(Arrays.copyOfRange(nums,l,m),target,l);
                }
                if(nums[m]<=target && nums[r]>=target){
                    //targetwould be in right section
                    System.out.println("Number should be between indexes: "+m + " " + r);
                    return binarySearch(Arrays.copyOfRange(nums,m,r),target,m);
                }
                l=m+1;
            }else{
                r=m-1;
            }

        }

        return -1;
    }

    public int binarySearch(int[] nums,int target,int startIndex){
        int l = 0, r = nums.length-1;
        while(l<=r){
            int m = l+ (r-l)/2;
            if(nums[m]==target){
                return startIndex+m;
            }else if(nums[m]<target){
                l=m+1;
            }else{
                r=m-1;
            }

        }
        return -1;
    }
}

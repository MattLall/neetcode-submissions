class Solution {
    public int search(int[] nums, int target) {
        int smallestIndex=-1;
        int l = 0, r = nums.length-1;
        while(l<=r){
            int m = l + (r-l)/2;
            if(m==target){
                return m;
            }

            if(nums[l]<nums[r]){
                smallestIndex=(Math.min(nums[l],nums[smallestIndex])==nums[smallestIndex]) ? smallestIndex : l;
                break;
            }
            smallestIndex=(Math.min(nums[m],nums[smallestIndex])==nums[smallestIndex]) ? smallestIndex : m;
            if(nums[l]<nums[m]){
                r=m-1;
            }else{
                l=m+1;
            }
        }

        int targIndex = binarySearch(Arrays.copyOfRange(smallestIndex,nums.length),target);

        if(targIndex!=-1){
            return targIndex;
        }
        return binarySearch(Arrays.copyOfRange(0,smallestIndex+1),target);
    }

    public int binarySearch(int[] nums,int target){
        int l = 0, r = nums.length-1;
        while(l<=r){
            int m = l+ (r-l)/2;
            if(nums[m]==target){
                return m;
            }else if(nums[m]<target){
                l=m+1;
            }else{
                r=m-1;
            }

        }
        return -1;
    }
}

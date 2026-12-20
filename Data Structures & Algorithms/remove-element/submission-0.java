class Solution {
    public int removeElement(int[] nums, int val) {
        int k = nums.length;

        int l = 0, r = k - 1;
        while (l < r) {
            while (nums[r] == val) {
                r--;
                k--;
            }
            if (nums[l] == val) {
                int tmp = nums[l];
                nums[l] = nums[r];
                nums[r] = tmp;
            }
            l++;
        }

        return k;
    }
}
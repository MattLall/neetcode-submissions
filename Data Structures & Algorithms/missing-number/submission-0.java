class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int out = n;
        for (int i = 0; i < n; i++) {
            System.out.println(Integer.toBinaryString(out));
            System.out.println(Integer.toBinaryString(i));
            System.out.println(Integer.toBinaryString(nums[i]));
            System.out.println(Integer.toBinaryString(i^nums[i]));
            System.out.println("-_-");
            out ^=i^nums[i];
        }
            System.out.println(Integer.toBinaryString(out));


        return out;
    }
}

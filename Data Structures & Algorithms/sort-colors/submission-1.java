class Solution {
    public void sortColors(int[] nums) {
        int zero = 0, one = 0, two = 0;
        for (int n : nums) {
            switch (n) {
                case 0 -> {
                    nums[two] = 2;
                    nums[one] = 1;
                    nums[zero] = 0;
                    one++;
                    two++;
                    zero++;
                }
                case 1 -> {
                    nums[two] = 2;
                    nums[one] = 1;
                    one++;
                    two++;
                }
                case 2 -> {
                    nums[two] = 2;
                    two++;
                }
            }
        }
    }
}

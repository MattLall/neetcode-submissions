class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while (!set.contains(n)) {
            if (n == 1) {
                return true;
            }
            set.add(n);
            int x = n;
            int sum = 0;
            while (x > 0) {
                int digit = x % 10;
                digit = digit * digit;
                sum += digit;
                x /= 10;
            }
            n = sum;
        }

        return false;
    }
}

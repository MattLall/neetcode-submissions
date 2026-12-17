class Solution {
    public double myPow(double x, int n) {
        double res = x;
        if (n == 0 || x == 1) {
            return 1;
        }
        if (x == -1) {
            return n % 2 == 0 ? 1 : -1;
        }

        if (n >= 0) {
            for (int i = 0; i < n - 1; i++) {
                res *= x;
            }
        } else {
            for (int i = 0; i >= n; i--) {
                res /= x;
            }
        }
        return res;
    }
}

class Solution {
    public double myPow(double x, int n) {
        double res = x;
        if (n == 0) {
            return 1;
        }
        if (x == 1 || x == -1) {
            return x;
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

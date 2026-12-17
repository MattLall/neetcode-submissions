class Solution {
    public double myPow(double x, int n) {
        if (n == 0 || x == 1) {
            return 1;
        }
        if (x == -1) {
            return n % 2 == 0 ? 1 : -1;
        }
        if (x == 0) {
            return 0;
        }

        double res = 1;

        long power = n;
        if(power<0){
            power = -power;
        }
        
        while (power > 0) {
            if (power % 2 != 0) {
                res *= x;
            }
            x = x * x;
            power /= 2;
        }
        return n >= 0 ? res : 1 / res;
    }
}

class Solution {
    public double myPow(double x, int n) {
        if (n == 0 || x == 1) {
            return 1;
        }
        if (x == -1) {
            return n % 2 == 0 ? 1 : -1;
        }
        if(x==0){
            return 0;
        }

        if (n % 2 != 0) {
            double res = x;
            int pow = n >= 0 ? n : n * -1;

            for (int i = 0; i < pow - 1; i++) {
                res *= x;
            }
            if (n < 0) {
                res = 1 / res;
            }
            return res;
        }else{
            double res = myPow(x,n/2);
            return res*res;
        }
    }
}

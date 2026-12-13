class Solution {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = sumOfSquares(n);

        while (slow != fast) {
            slow = sumOfSquares(slow);
            fast = sumOfSquares(sumOfSquares(fast));
        }
        return fast == 1;
    }

    public int sumOfSquares(int x) {
        int sum = 0;
        while (x != 0) {
            int digit = x % 10;
            digit = digit * digit;
            sum += digit;
            x /= 10;
        }

        return sum;
    }
}

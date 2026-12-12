class Solution {
    public int getSum(int a, int b) {
        int res = 0;
        int mask = 0xFFFFFFFF;

        int carry = 0;
        for (int i = 0; i < 32; i++) {
            int bitA = (a >> i) & 1;
            int bitB = (b >> i) & 1;
            int cur_bit = bitA ^ bitB ^ carry; // cur_bit=1 if ONLY one of bitA, bitB and carry =1
            carry = (bitA & bitB)
                | (carry & (bitA ^ bitB)); // Carry = 1 if bitA and bitB match, OR if carry already =
                                          // 1 & (bitA XOR bitB ) =1
                if (cur_bit != 0) {
                res |= (1 << i); //adds an additional bit to the front of res;
            }
        }

//convert to signed integer if res is negative
        // if(res > 0x7FFFFFFF){
        //     res=~(res ^ mask);
        // }

        return res;
    }
}

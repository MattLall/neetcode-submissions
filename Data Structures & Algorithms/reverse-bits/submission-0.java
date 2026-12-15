class Solution {
    public int reverseBits(int n) {


        int shift = 32-Integer.toBinaryString(n).length();
        return n<<shift;

    }
}

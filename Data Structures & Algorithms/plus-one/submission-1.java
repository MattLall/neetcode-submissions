class Solution {
    public int[] plusOne(int[] digits) {
        if(digits[digits.length-1]<9){
            digits[digits.length-1]+=1;
            return digits;
        }
        ArrayList<Integer> out = new ArrayList<>();
        int carry = 1;
        for (int i = digits.length-1; i >= 0; i--) {
            int dig = digits[i] + carry;
            if (dig == 10) {
                carry = 1;
                dig = 0;
            } else {
                carry = 0;
            }
            out.add(0, dig);
        }

        if (carry == 1) {
            out.add(0, 1);
        }
        int[] result = out.stream().mapToInt(Integer::intValue).toArray();
        return result;
    }
}

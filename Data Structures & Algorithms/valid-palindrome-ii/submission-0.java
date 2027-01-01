class Solution {
    public boolean validPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        int removals = 0;
        while (l <= r) {
            if (s.charAt(l) != s.charAt(r)) {
                if (removals == 1) {
                    return false;
                }
                if (s.charAt(l + 1) == s.charAt(r)) {
                    l++;
                    removals++;
                } else if (s.charAt(l) == s.charAt(r - 1)) {
                    r--;
                    removals++;
                } else {
                    return false;
                }
            } else {
                l++;
                r--;
            }
        }

        return true;
    }
}
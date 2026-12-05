class Solution {
    public int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        int[][] memo = new int[m + 1][n + 1];
        for (int[] me : memo) {
            me[n] = 1;
        }

        for (int i = m-1; i >= 0; i--) {
            for (int j = n-1; j >= 0; j--) {
                memo[i][j] = memo[i + 1][j];
                if (s.charAt(i) == t.charAt(j)) {
                    memo[i][j] += memo[i + 1][j + 1];
                }
            }
        }

        return memo[0][0];
    }
}

class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        Boolean[][] memo = new Boolean[s1.length() + 1][s2.length() + 1];
        if (s3.length() != (s1.length() + s2.length())) {
            return false;
        }
        return dfs(s1, s2, s3, 0, 0, memo);
    }

    public boolean dfs(String s1, String s2, String s3, int i, int j, Boolean[][] memo) {
        int k = i + j;
        if (k >= s3.length()) {
            return true;
        }
        if (memo[i][j] != null) {
            return memo[i][j];
        }
        boolean s1Check = false;
        boolean s2Check = false;
        if (i < s1.length() && s1.charAt(i) == s3.charAt(k)) {
            s1Check = dfs(s1, s2, s3, i + 1, j,memo);
        }

        if (j < s2.length() && s2.charAt(j) == s3.charAt(k)) {
            s2Check = dfs(s1, s2, s3, i, j + 1,memo);
        }

        return memo[i][j]=s1Check || s2Check;
    }
}

class Solution {
    int[][] memo;
    public int longestCommonSubsequence(String text1, String text2) {
        memo = new int[text1.length()][text2.length()];
        for (int[] i : memo) {
            Arrays.fill(i, -1);
        }
        return dfs(0, 0, text1, text2);
    }

    public int dfs(int i, int j, String t1, String t2) {
        if (i >= t1.length() || j >= t2.length()) {
            return 0;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        if (t1.charAt(i) == t2.charAt(j)) {
            return memo[i][j] = 1+dfs(i + 1, j + 1, t1, t2);
        }

        return memo[i][j] = Math.max(dfs(i + 1, j, t1, t2), dfs(i, j + 1, t1, t2));
    }
}

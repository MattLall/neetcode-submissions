class Solution {
    int[][] memo;
    public int numDistinct(String s, String t) {
        memo = new int[s.length()][t.length()];
        for (int[] m : memo) {
            Arrays.fill(m, -1);
        }
        return dfs(s, t, 0, 0);
    }

    public int dfs(String s, String t, int si, int ti) {
        if (ti >= t.length()) {
            return 1;
        }
        if (si >= s.length()) {
            return 0;
        }
        if (memo[si][ti] != -1) {
            return memo[si][ti];
        }
        int count = 0;
        if (s.charAt(si) == t.charAt(ti)) {
            count += dfs(s, t, si + 1, ti + 1);
        }

        return memo[si][ti] = count + dfs(s, t, si + 1, ti);
    }
}

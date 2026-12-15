class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        return dfs(s, p, 0, 0, m, n);
    }

    public boolean dfs(String s, String p, int i, int j, int m, int n) {
        if (j == n) {
            return i == m;
        }

        boolean match = i < m && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

        if (j + 1 < n && p.charAt(j + 1) == '*') {
            return dfs(s, p, i, j + 2, m, n) || (match && dfs(s, p, i + 1, j, m, n));
        }

        if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.') {
            return dfs(s, p, i + 1, j + 1, m, n);
        }
        if (match) {
            return dfs(s, p, i + 1, j + 1, m, n);
        }
        return false;
    }
}

class Solution {
    Map<Integer, Integer> map = new HashMap<>();

    public int longestCommonSubsequence(String text1, String text2) {
        return dfs(0, 0, text1, text2);
    }

    public int dfs(int i1, int i2, String t1, String t2) {
        if (i1 >= t1.length() || i2 >= t2.length()) {
            return 0;
        }

        if (t1.charAt(i1) == t2.charAt(i2)) {
            if (!map.containsKey(i1)) {
                map.put(i1, 1 + dfs(i1 + 1, i2 + 1, t1, t2));
            }

            return map.get(i1);
        }

        return Math.max(dfs(i1 + 1, i2, t1, t2), dfs(i1, i2 + 1, t1, t2));
    }
}

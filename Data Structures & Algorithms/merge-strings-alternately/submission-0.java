class Solution {
    public String mergeAlternately(String word1, String word2) {
        int p1 = 0, w1 = word1.length();
        int p2 = 0, w2 = word2.length();
        StringBuilder res = new StringBuilder();
        boolean toggle = true;
        while (p1 < w1 || p2 < w2) {
            if (toggle) {
                if (p1 < w1) {
                    res.append(word1.charAt(p1));
                    p1++;
                }
            } else {
                if (p2 < w2) {
                    res.append(word2.charAt(p2));
                    p2++;
                }
            }

            toggle = !toggle;
        }

        return res.toString();
    }
}
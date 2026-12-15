class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        return findWord(0, s, wordDict);
    }

    public boolean findWord(int i, String s, List<String> wordDict) {
        if (i == s.length()) {
            return true;
        }

        for (int x = i; x <= s.length(); x++) {
            String sub = s.substring(i, x);
            for (String word : wordDict) {
                if (sub.equals(word)) {
                    if (findWord(x, s, wordDict)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

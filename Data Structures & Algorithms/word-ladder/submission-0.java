class Solution {
    int minVal = Integer.MAX_VALUE;
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Map<String, List<String>> wordMap = new HashMap<>();
        wordMap.put(beginWord, new ArrayList<>());
        for (String s : wordList) {
            wordMap.put(s, new ArrayList<>());
        }

        for (int i = -1; i < wordList.size(); i++) {
            String s1;
            if (i == -1) {
                s1 = beginWord;
            } else {
                s1 = wordList.get(i);
            }
            for (int j = i + 1; j < wordList.size(); j++) {
                String s2 = wordList.get(j);
                if (wordDiff(s1, s2) == 1) {
                    wordMap.get(s1).add(s2);
                    wordMap.get(s2).add(s1);
                }
            }
        }

        dfs(wordMap, beginWord, endWord, 1, new HashSet<>());

        return minVal == Integer.MAX_VALUE ? 0 : minVal;
    }

    public int wordDiff(String s1, String s2) {
        if (s1 == s2) {
            return 0;
        }
        int diffCount = 0;
        for (int x = 0; x < s1.length(); x++) {
            if (s1.charAt(x) != s2.charAt(x)) {
                diffCount++;
                if (diffCount > 1) {
                    return 2;
                }
            }
        }
        return diffCount;
    }

    public void dfs(
        Map<String, List<String>> wordMap, String word, String target, int depth, Set<String> set) {
        List<String> list = wordMap.get(word);
        if (list.contains(target)) {
            minVal = Math.min(minVal, depth + 1);
            return;
        }
        for (String s : list) {
            if (!set.contains(s)) {
                set.add(s);
                dfs(wordMap, s, target, depth + 1,set);
                set.remove(s);
            }
        }
    }
}

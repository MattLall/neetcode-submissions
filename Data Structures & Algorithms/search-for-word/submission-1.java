class Solution {
    Set<Pair<Integer, Integer>> set = new HashSet<>();
    public boolean exist(char[][] board, String word) {
        for (int x = 0; x < board.length; x++) {
            for (int y = 0;y < board[0].length; y++) {
                if (backtrack(new Pair(x, y), board, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean backtrack(Pair<Integer, Integer> coord, char[][] board, String word, int i) {
        int x = coord.getKey();
        int y = coord.getValue();
        if (x >= board.length || x < 0) {
            return false;
        }
        if (y >= board[0].length || y < 0) {
            return false;
        }

        if (board[x][y] != word.charAt(i)) {
            return false;
        }
        if(set.contains(new Pair(x,y))){
            return false;
        }
        if (i == word.length() - 1) {
            return true;
        }
        set.add(coord);

        if (backtrack(new Pair(x + 1, y), board, word, i + 1)) {
            return true;
        }
        if (backtrack(new Pair(x - 1, y), board, word, i + 1)) {
            return true;
        }
        if (backtrack(new Pair(x, y + 1), board, word, i + 1)) {
            return true;
        }
        if (backtrack(new Pair(x, y - 1), board, word, i + 1)) {
            return true;
        }
        set.remove(set.size() - 1);
        return false;
    }
}

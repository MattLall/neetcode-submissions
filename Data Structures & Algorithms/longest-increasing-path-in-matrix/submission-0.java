class Solution {
    int[][] dirs = new int[][] {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    int ROWS;
    int COLS;
    int[][] memo;
    public int longestIncreasingPath(int[][] matrix) {

        ROWS = matrix.length;
        COLS = matrix[0].length;
        memo = new int[ROWS][COLS];
        for(int[] m : memo){
            Arrays.fill(m,-1);
        }
        int length = 0;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                length = Math.max(length, dfs(matrix, i, j));
            }
        }
        return length;
    }

    public int dfs(int[][] matrix, int x, int y) {
        int ROWS = matrix.length;
        int COLS = matrix[0].length;
        if(memo[x][y]!=-1){
            return memo[x][y];
        }
        int curr = matrix[x][y];
        int length = 0;
        for (int[] d : dirs) {
            int nextX = x + d[0];
            int nextY = y + d[1];
            if (nextX < 0 || nextX >= ROWS || nextY < 0 || nextY >= COLS) {
                continue;
            }
            int next = matrix[nextX][nextY];
            if (next > curr) {
                length = Math.max(length, dfs(matrix, nextX, nextY));
            }
        }

        return memo[x][y]=length + 1;
    }
}

class Solution {
    int[][] directions = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    int INF = 2147483647;
    public void islandsAndTreasure(int[][] grid) {
        for (int x = 0; x < grid.length; x++) {
            for (int y = 0; y < grid[0].length; y++) {
                if (grid[x][y] == 0) {
                    for (int[] d : directions) {
                        dfs(grid, x + d[0], y + d[1], 1);
                    }
                }
            }
        }
    }

    public void dfs(int[][] grid, int x, int y, int moves) {
        if (x < 0 || y < 0 || x >= grid.length || y >= grid[0].length || grid[x][y] == -1
            || grid[x][y] == 0) {
            return;
        }

        if (grid[x][y] < moves) {
            return;
        }
        grid[x][y] = moves;
        for (int[] d : directions) {
            dfs(grid, x + d[0], y + d[1], moves+1);
        }
    }
}

class NumMatrix {
    int[][] sumRegion;
    public NumMatrix(int[][] matrix) {
        int n = matrix.length, m = matrix[0].length;
        sumRegion = new int[n][m];
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < m; j++) {
                sumRegion[i][j] = sum += matrix[i][j];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int res = 0;
        for (int r = row1; r <= row2; r++) {
            res += sumRegion[r][col2];
            if (col1 > 0) {
                res -= sumRegion[r][col1 - 1];
            }
        }
        return res;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */
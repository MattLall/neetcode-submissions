class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int t = 0, r = n, b = m, l = 0;
        ArrayList<Integer> out = new ArrayList<>();

        while (l < r && t < b) {
            // left to right
            for (int i = l; i < r; i++) {
                out.add(matrix[t][i]);
            }
            t++;

            // top to bottom
            for (int i = t; i < b; i++) {
                out.add(matrix[i][r - 1]);
            }
            r--;
            if (!(l < r && t < b))
                break;
            // right to left
            for (int i = r - 1; i >= l; i--) {
                out.add(matrix[b - 1][i]);
            }

            b--;
            // bottom to top
            for (int i = b - 1; i >= t; i--) {
                out.add(matrix[i][l]);
            }
            l++;
        }
        return out;
    }
}

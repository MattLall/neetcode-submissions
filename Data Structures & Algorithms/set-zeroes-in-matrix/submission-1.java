class Solution {
    public void setZeroes(int[][] matrix) {
        int r = matrix.length, c = matrix[0].length;
        Set<Integer> rows = new HashSet<>();
        Set<Integer> cols = new HashSet<>();

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (matrix[i][j] == 0) {
                    rows.add(i);
                    cols.add(j);
                }
            }
        }

        Iterator<Integer> iter = rows.iterator();
        while (iter.hasNext()) {
            int i = iter.next();
            for (int j = 0; j < c; j++) {
                matrix[i][j] = 0;
            }
        }

        iter = cols.iterator();
        while (iter.hasNext()) {
            int j = iter.next();
            for (int i = 0; i < r; i++) {
                matrix[i][j] = 0;
            }
        }
    }
}

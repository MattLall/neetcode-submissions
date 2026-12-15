class Solution {
    public void rotate(int[][] matrix) {
        int bounds= matrix.length;

        //flip rows
        for(int i =0;i<bounds/2;i++){
            int[] temp = matrix[(bounds-1)-i];
            matrix[(bounds-1)-i]=matrix[i];
            matrix[i]=temp;
        }
        
        //columns to rows
        for(int i = 0;i<bounds;i++){
            for(int j = i;j<bounds;j++){
                int temp = matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        
    }
}

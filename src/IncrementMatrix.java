public class IncrementMatrix {

    public int oddCells(int m, int n, int[][] indices) {
        int[][] matrix = new int[m][n];
        int count=0;
        int r = 0;
        int c = 0;
        for (int i = 0; i < indices.length; i++) {
            r = indices[i][0];
            c = indices[i][1];
//increment rows
            for (int j = 0; j < n; j++) {
                matrix[r][j]++;
            }
            // increment column
            for (int x = 0; x < m; x++) {
                matrix[x][c]++;
            }
        }

        for(int i=0; i< matrix.length; i++){
            for(int j=0;j<matrix[i].length; j++){
                if(matrix[i][j]%2!=0){
                    count++;
                }
            }
        }
        return count;
    }
}

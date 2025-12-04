package recurssion;

import java.util.List;

public class Nqueens {
    public static void main(String[] args) {
        int n = 4;
        char[][] board = new char[n][n];
        for (char[] row : board)
            java.util.Arrays.fill(row, '.');

        List<List<String>> result = new java.util.ArrayList<>();
        placequeen(board, 0, result);

        for (List<String> solution : result) {
            for (String row : solution)
                System.out.println(row);
            System.out.println();
        }
    }

    public static void placequeen(char[][] board, int row, List<List<String>> result){

        if (row == board.length) {
            result.add(construct(board));
            return;
        }

        for(int col=0; col<board.length; col++){
            if(isSafe(board, row, col)){
                board[row][col]='Q';
                placequeen(board, row + 1, result);
                board[row][col] = '.';
            }

        }
    }

    public static List<String> construct(char[][] board) {
        List<String> res = new java.util.ArrayList<>();
        for (char[] row : board)
            res.add(new String(row));
        return res;
    }

    public static boolean isSafe(char[][] board, int row, int col) {
        // column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }
        //check left diagnol
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 'Q') return false;

        // check right diagnol
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++)
            if (board[i][j] == 'Q') return false;

        return true;
    }
}

package Practice;

import java.util.List;

public class PuzzleSolver {
    public static void main(String[] args) {
        int[][] maze = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {0, 1, 0, 0},
                {1, 1, 1, 1}
        };
        int n = maze.length;
        boolean[][] visited = new boolean[n][n];
        String path="";
        solver(maze, visited, 0, 0, path);


    }

    public static void solver(int[][] board, boolean[][] visited, int row, int col, String path) {
        int n = board.length;
        if (row == n - 1 && col == n - 1) {
            System.out.println("Path: " + path);
            return;
        }
        if (row < 0 || col < 0 || row >= n || col >= n || board[row][col] == 0 || visited[row][col]) {
            return;
        }
        visited[row][col] = true;
        solver(board, visited, row + 1, col, path + "D");
        solver(board, visited, row, col + 1, path + "R");
        solver(board, visited, row - 1, col, path + "U");
        solver(board, visited, row, col - 1, path + "L");
    }


}

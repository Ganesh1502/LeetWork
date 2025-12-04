package recurssion;

public class MazeSolver {
    public static void main(String[] args) {
        int[][] maze = {
                {1, 0, 0},
                {1, 1, 0},
                {0, 1, 1}
        };
        int n = maze.length;
        boolean[][] visited = new boolean[maze.length][];
        for (int i = 0; i < maze.length; i++) {
            visited[i] = new boolean[maze[i].length];
        }
        solveMaze(maze, visited, 0, 0, "");
    }

    public static void solveMaze(int[][] maze, boolean[][] visited, int row, int col, String path) {
        int n = maze.length;

        if (row == n - 1 && col == maze[row].length - 1) {
            System.out.println("Path: " + path);
            return;
        }

        if (row < 0 || col < 0 || row >= n || col >= maze[row].length || maze[row][col] == 0 || visited[row][col]) {
            return;
        }

        visited[row][col] = true;

        solveMaze(maze, visited, row + 1, col, path + "D");
        solveMaze(maze, visited, row, col + 1, path + "R");
        visited[row][col] = false;
    }
}

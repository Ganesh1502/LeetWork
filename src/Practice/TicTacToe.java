package Practice;

import java.util.*;

public class TicTacToe {


    static char[][] board = new char[3][3];

    static int player1count = 0;
    static int player2count = 0;


    public static List tictacker(int n) {
        Map<Integer, List<Integer>> sortedMap = new TreeMap<>();
        sortedMap.put(1, Arrays.asList(0, 0));
        sortedMap.put(2, Arrays.asList(0, 1));
        sortedMap.put(3, Arrays.asList(0, 2));
        sortedMap.put(4, Arrays.asList(1, 0));
        sortedMap.put(5, Arrays.asList(1, 1));
        sortedMap.put(6, Arrays.asList(1, 2));
        sortedMap.put(7, Arrays.asList(2, 0));
        sortedMap.put(8, Arrays.asList(2, 1));
        sortedMap.put(9, Arrays.asList(2, 2));

        return sortedMap.get(n);
    }

    public static void firstPlayer() {
        Scanner player1 = new Scanner(System.in);
        System.out.println("Player 1");
        List<Integer> list = tictacker(player1.nextInt());
        if (isValid(board, list)) {
            int row = list.get(0);
            int col = list.get(1);
            board[row][col] = 'X';
            player1count++;
            printBoard(board);
            secondPlayer();
        } else {
            System.out.println("invalid cell, select another one");
            firstPlayer();
        }
    }

    public static void secondPlayer() {
        Scanner player2 = new Scanner(System.in);
        System.out.println("Player 2");
        List<Integer> list = tictacker(player2.nextInt());
        if (isValid(board, list)) {
            int row = list.get(0);
            int col = list.get(1);
            board[row][col] = 'O';
            printBoard(board);
            player2count++;
        } else {
            System.out.println("invalid cell, select another one");
            secondPlayer();
        }
    }




public static void isFirstWinner(char[][] board) {
    for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board.length; j++) {
            if (board[i][j] == 'X') {
                System.out.println("Player one is the Winner");
            } else if (board[j][i] == 'X') {
                System.out.println("Player one is the Winner");
            }
        }
    }
    // diagnol check
    for (int i = 0, j = 0; i < board.length; i++, j++) {
        if (board[i][j] == 'X') {
            System.out.println("Player one is winner");
        }
    }
}

public static void isWinner(char[][] board) {
    if (TicTacToe.player1count == 3) {

        if (board[0][0] == 'X') {
            isFirstWinner(board);
        } else {
            System.out.println("player 2 is the winner");
        }
    }

}

public static void printBoard(char[][] board){
    for(int i=0; i < board.length; i++){
        System.out.println(Arrays.toString(board[i]));
    }
}

public static boolean isValid(char[][] board, List<Integer> integers) {
    //row check
    int row = integers.get(0);
    int col = integers.get(1);

    if (board[row][col] != '\u0000') {
        return false;
    }
    return true;
}

public static void main(String[] args) {
    System.out.println("Tic Tac Toe");
    printBoard(TicTacToe.board);
    while(TicTacToe.player1count<3){
        TicTacToe.firstPlayer();
    }
    isWinner(TicTacToe.board);
}
}


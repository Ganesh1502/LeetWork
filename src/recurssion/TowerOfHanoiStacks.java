package recurssion;

import java.util.Stack;

public class TowerOfHanoiStacks {

    public static void moveDisks(int n, Stack<Integer> source, Stack<Integer> auxiliary, Stack<Integer> destination) {
        if (n == 1) {
            int disk = source.pop();
            System.out.println(disk);
            destination.push(disk);
            System.out.println("Move disk " + disk);
            printStacks(source, auxiliary, destination);
            return;
        }

        moveDisks(n - 1, source, destination, auxiliary);

        int disk = source.pop();
        destination.push(disk);
        System.out.println("Move disk " + disk);
        printStacks(source, auxiliary, destination);

        moveDisks(n - 1, auxiliary, source, destination);
    }

    private static void printStacks(Stack<Integer> A, Stack<Integer> B, Stack<Integer> C) {
        System.out.println("A: " + A);
        System.out.println("B: " + B);
        System.out.println("C: " + C);
        System.out.println("-----------------");
    }

    public static void main(String[] args) {
        int n = 3;
        Stack<Integer> A = new Stack<>();
        Stack<Integer> B = new Stack<>();
        Stack<Integer> C = new Stack<>();

        for (int i = n; i >= 1; i--) {
            A.push(i);
        }

        System.out.println("Initial:");
        printStacks(A, B, C);

        moveDisks(n, A, B, C);

        System.out.println("Final:");
        printStacks(A, B, C);
    }
}

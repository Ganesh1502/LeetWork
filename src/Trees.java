import java.util.Scanner;


class Node {
    int value;
    Node left;
    Node right;

    Node(int value) {
        this.value = value;
    }
}

public class Trees {

    private Node root;

    public void populate(Scanner scanner) {
        System.out.println("Enter node value: ");
        int value = scanner.nextInt();
        root = new Node(value);
        populate(scanner, root);
    }

    private void populate(Scanner scanner, Node node) {
        System.out.println("Want to enter left");
        boolean left = scanner.nextBoolean();
        if (left) {
            int value = scanner.nextInt();
            node.left = new Node(value);
            populate(scanner, node.left);
        }
        System.out.println("Want to enter right");
        boolean right = scanner.nextBoolean();
        if (right) {
            int val = scanner.nextInt();
            node.right = new Node(val);
            populate(scanner, node.right);
        }
    }

    public void display() {
        display(root);
    }

    private void display(Node node) {
        if (node == null) {
            return;
        }
        System.out.println(node.value);
        display(node.left);
        display(node.right);
    }

    public void inOrder() {
        inOrder(root);
    }

    public void inOrder(Node node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);       // 1. Left
        System.out.println(node.value);  // 2. Root
        inOrder(node.right);
    }


    public static void main(String[] args) {
        Trees tree = new Trees();
        Scanner scanner = new Scanner(System.in);
        tree.populate(scanner);
//        tree.display();
        tree.inOrder();
    }
}


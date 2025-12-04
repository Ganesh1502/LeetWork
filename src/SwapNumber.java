public class SwapNumber {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        swap(a, b);
    }

    public static void swap(int a, int b) {

        int temp = a;
        a = b;
        b = temp;
        System.out.println(a);
        System.out.println(b);
    }
}

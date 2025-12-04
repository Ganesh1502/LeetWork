public class LcmOfNumbers {

    public static void main(String[] args) {
        System.out.println(lcm(12, 18));

    }

    public static int lcm(int a, int b) {
        int lc = a * b / hcf(a, b);
        return lc;
    }

    public static int hcf(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}

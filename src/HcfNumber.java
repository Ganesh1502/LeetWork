public class HcfNumber {

    public static void main(String[] args) {
        System.out.println(hcf(12, 33));
    }

    /**
     * This method uses Euclidean algorithm to find the hcf in most efficient way
     * @param a
     * @param b
     * @return
     */
    public static int hcf(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}

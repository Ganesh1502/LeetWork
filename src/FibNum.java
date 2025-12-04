public class FibNum {
    public static void main(String[] args) {
        System.out.println(fibnumber());
    }
    static int sum = 0;
    static int start = 0;
    static int oneUp = 1;
    static int count=2;
    public static int fibnumber() {
        while (count < 5) {
            sum = start + oneUp;
            start = oneUp;
            oneUp = sum;
            count++;
            fibnumber();
        }
        return sum;
    }
}

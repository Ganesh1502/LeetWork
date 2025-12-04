public class CountNums {
    public static void main(String[] args) {
        int n = 123478747;
        int k = 4;
        int count = 0;

        while (n > 0) {
            int reminder = n % 10;
            if (reminder == k) {
                count++;
            }
            n = n / 10;
        }
        System.out.println(count);
    }
}

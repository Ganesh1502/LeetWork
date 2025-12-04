package recurssion;

public class CountZeros {
    public static void main(String[] args) {
        int cnt = countZeros(3020);
        System.out.println(cnt);
    }

    public static int countZeros(int n) {
        if (n == 0) {
            return 0;
        }

        int lastDigit = n % 10;
        int rest = countZeros(n / 10);

        if (lastDigit == 0) {
            return 1 + rest;
        } else {
            return rest;
        }
    }
}

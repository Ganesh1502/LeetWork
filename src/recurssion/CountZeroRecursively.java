package recurssion;

public class CountZeroRecursively {
    public static void main(String[] args) {
        System.out.println(count(011001, 0));
    }

    public static int count(int num, int cnt) {
        if (num == 0) {
            return cnt == 0 ? 1 : cnt; // Special case: count(0) should return 1
        }

        int res = num % 10;
        if (res == 0) {
            cnt++;
        }
        num = num / 10;
        return count(num, cnt);

    }
}

public class SquareRootOfN {
    public static void main(String[] args) {
        System.out.println(findRoot(16));
    }

    static int findRoot(int n) {
        int ans = 0;
        int low = 1;
        int high = n / 2;
        if (n != 0 || n < 0) {
            if (n == 1) {
                return 1;
            }

            while (low <= high) {
                int mid = n / 2;
                int sq = mid * mid;
                if (sq == n) {
                    return sq;
                }
                if (sq < n) {
                    ans=mid;
                    low=mid + 1;
                }
              else{
                    high=mid-1;
                }

            }
        }
        return ans;

    }
}

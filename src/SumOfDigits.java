public class SumOfDigits {
    int ans =0;
    public static void main (String args[]){
        System.out.println(sum(1234));
    }

    public static int sum(int n){
        if(n<1){
            return 0;
        }
        int m = n%10;
        return m + sum(n/10);

    }
}

import java.util.Scanner;

public class FibNumbers {
    public static void main(String[] args) {
        int a =0;
        int b=1;
        int fib=0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number for fib series");
        int n = sc.nextInt();
        for(int i=2; i<n; i++){
            fib=a+b;
            a=b;
            b=fib;
        }
        System.out.println(fib);
    }
}

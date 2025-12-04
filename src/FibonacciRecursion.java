public class FibonacciRecursion {

    public static void fibonacci(int n) {
        int i = 0; // first Fibonacci number
        int x = 1; // second Fibonacci number
        fibonacciHelper(i, x, n);
    }
    public static void fibonacciHelper(int i, int x, int n){

        if(i>n){
            return;
        }
        System.out.print(i + " ");
        int y=i+x;
        i=x;
        x=y;
        fibonacciHelper(i,x,n);
    }

    public static void main(String args[]){
        int x=100;
        fibonacci(x);
    }
}

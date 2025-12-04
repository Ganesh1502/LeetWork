public class FibonacciNonRecursive {
    public static int fib(int n) {
        if (n == 0) return 0; // Base case: F(0) = 0
        if (n == 1) return 1; // Base case: F(1) = 1

        int a = 0, b = 1; // Start with F(0) = 0, F(1) = 1
        for (int i = 2; i <= n; i++) {
            int temp = a + b; // Calculate the next Fibonacci number
            a = b; // Update a to the current Fibonacci number
            b = temp; // Update b to the next Fibonacci number
        }
        return b; // b holds F(n)
    }

    public static void main(String args[]){
        int n=10;
        System.out.println(fib(n));
    }
}

public class Demo {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        findFib(n);
    }

    public static void findFib(int n) {
        int a = 0;
        int b = 1;
        int fib = 0;
       for(int i=2; i<=n; i++) {
           fib= a+b;
           a=b;
           b=fib;
       }
        System.out.println(fib);
    }
}

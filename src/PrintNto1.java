public class PrintNto1 {
    public static void printNums(int n) {
        int i=0;
        if (n<=i) {
            return;
        }
        System.out.println(n);
        printNums(n-1);
    }
    public static void main(String args[]){
        int n = 5;
        printNums(n);
    }
}

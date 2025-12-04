package recurssion;

public class printNumbersNto1 {

    public static void main(String[] args) {
        try {
            printNumber(-1);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void printNumber(int n) {
        if (n == 0) {
            return;
        }
        if(n<0){
            throw new RuntimeException("Negative number");
        }
        System.out.println(n);

        printNumber(n - 1);
    }
}


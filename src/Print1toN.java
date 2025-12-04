public class Print1toN {

    public static void printNums(int i, int n) {
        if (i > n) {
            return;
        }
        System.out.println(i);
        printNums(i + 1, n);
    }
    public static void main(String args[]){
        int i=1;
        int n = 5;
        printNums(i, n);
    }
}


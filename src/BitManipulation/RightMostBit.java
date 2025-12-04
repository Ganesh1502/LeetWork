package BitManipulation;

public class RightMostBit {
    public static void main(String[] args) {
        System.out.println(rightSetBit(6));
    }

    public static int rightSetBit(int n){
        if(n>0){
           n= n&(~n + 1);
           return n;
        }
        return -1;
    }
}

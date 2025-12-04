package recurssion;

public class Print1toN
{
    public static void main(String[] args) {
        printNum(7);
    }
    public static void printNum(int n){
      if(n==0){
          return;
      }
        printNum(n-1);
        System.out.println(n);

    }
}

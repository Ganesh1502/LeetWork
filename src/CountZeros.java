public class CountZeros {

    public static void main(String args[]){
        System.out.println(countZeros(3020));
    }

    public static int countZeros(int n){
        if(n==0){
            return 1;
        }
        return zero(n, 0);
    }

    public static int zero(int n, int count){
        if(n==0){
            return count;
        }

       if(n%10 == 0)
       {
           count++;
       }
        return  zero(n/10, count);

    }
}

public class MultiplyNosRecurs {
    public static void main(String args[]){
        System.out.println(sum(2, 8));
    }
    public static int sum(int a, int b){
        if(b==0){
            return 0;
        }
       return a+sum(a,b-1);
    }
}

public class PrintNames {
    public static String recrusiveNames(String name, int n){
        if(n==0){
            return "";
        }
        else{
           return (name + "\n" +recrusiveNames(name, n-1));
        }

    }

    public static void main(String args[]){
        int n1=3;
        String nam = "Gems";
        System.out.println(recrusiveNames(nam, n1));
    }
}

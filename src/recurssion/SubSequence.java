package recurssion;

public class SubSequence {
    public static void main(String[] args) {
        subSetChars("", "BNE");
    }
    public static void subSetChars(String processed, String actual){
        if(actual.isEmpty()){
            System.out.println(processed);
            return;
        }
        char ch = actual.charAt(0);
//        System.out.println("Include: " + ch + " in " + processed);
        subSetChars(processed+ch, actual.substring(1));
//        System.out.println("Exclude: " + ch + " from " + processed);
        subSetChars(processed, actual.substring(1));
    }
}

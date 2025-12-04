public class SwapString {
    public static void main(String[] args) {
        int[] nums = {4,5,6,7,0,2,1,3};
        System.out.println(restoreString("codeleet", nums));
    }
    public static String restoreString(String s, int[] indices) {
        char temp;
        StringBuilder sr = new StringBuilder(s);
        for (int i=0; i<indices.length; i++){
            temp=sr.charAt(i);
            char x = sr.charAt(indices[i]);
            sr.setCharAt(i, x);
            sr.setCharAt(indices[i], temp);
        }
        String swapped = sr.toString();
        return swapped;
    }
}

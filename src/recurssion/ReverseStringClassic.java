package recurssion;

public class ReverseStringClassic {
    public static void main(String[] args) {
        String word = "ABC";
        System.out.println(reverse(word, word.length()-1, new String()));
    }

    public static String reverse(String word, int index, String result) {
        if (index < 0) {
            return result;
        }
//        result = String.valueOf(word.charAt(index));
        return reverse(word, index - 1, result + String.valueOf(word.charAt(index)));
    }
}

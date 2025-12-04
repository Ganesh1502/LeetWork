package recurssion;

public class ReverseString {
    public static void main(String[] args) {
        String word = "ABC";
        reverse(word, word.length()-1, new StringBuilder());
    }
    public static void reverse(String word, int index, StringBuilder str){
        if (index < 0) {
            System.out.println(str.toString());
            return;
        }
            str.append(word.charAt(index));
            reverse(word, index-1, str);
        }
    }


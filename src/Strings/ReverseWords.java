package Strings;

import java.util.Arrays;

public class ReverseWords {
    public static void main(String[] args) {
        reverseWords("World Hello");
    }

    public static void reverseWords(String words){
        String regex = "\\s+";
        String[] reve = words.split(regex);
        StringBuilder str = new StringBuilder();
        System.out.println(reve.length);

        for(int i=reve.length-1; i>=0; i--) {
            str.append(reve[i]).append(" ");
        }
        System.out.println(str.toString());
    }
}

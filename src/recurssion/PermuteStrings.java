package recurssion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PermuteStrings {
    public static void main(String[] args) {
        System.out.println(permute("ABC", new ArrayList<String>(), new String()));
    }

    public static List<String> permute(String word, List<String> result, String current) {

        if(current.length()==word.length()){
            result.add(current);
        }
        for (int i = 0; i < word.length(); i++) {
            if (current.contains(String.valueOf(word.charAt(i)))) {
                continue;
            }
            permute(word, result, current + String.valueOf(word.charAt(i)));

        }
        return result;
    }
}

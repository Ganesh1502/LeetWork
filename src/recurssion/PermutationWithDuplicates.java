package recurssion;

import java.util.HashSet;
import java.util.Set;

public class PermutationWithDuplicates {
    public static void main(String[] args) {
        Set<String> result = new HashSet<>();
        String word = "AAB";
        System.out.println(permute(word, result, "", new boolean[word.length()]));
    }

    public static Set<String> permute(String word, Set<String> result, String current, boolean[] used) {

        if (current.length() == word.length()) {
            result.add(current);
        }

        for (int i = 0; i < word.length(); i++) {
            if (used[i]) {
                continue;
            }
            used[i]=true;
            permute(word, result, current + String.valueOf(word.charAt(i)), used);
            used[i]=false;
        }
        return result;
    }
}

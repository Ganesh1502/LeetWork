package recurssion;

import java.util.ArrayList;
import java.util.List;

public class PermutationString {
    public static void main(String[] args) {
        String word = "ABC";
        List<String> results = new ArrayList<>();
        permute(word, new StringBuilder(), results, new boolean[word.length()]);
        System.out.println(results);
    }

    public static void permute(String word, StringBuilder current, List<String> results, boolean[] used) {
        if (current.length() == word.length()) {
            results.add(current.toString());
            return;
        }
        for (int i = 0; i < word.length(); i++) {
            if (!used[i]) { // Check if the character at index i is used
                used[i] = true; // Mark as used
                current.append(word.charAt(i)); // Add character to current permutation
                permute(word, current, results, used); // Recurse
                current.deleteCharAt(current.length() - 1); // Backtrack: remove last character
                used[i] = false; // Mark as unused
            }
        }
    }
}

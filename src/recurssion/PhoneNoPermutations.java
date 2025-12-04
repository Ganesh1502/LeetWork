package recurssion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneNoPermutations {

    public static void main(String[] args) {
        List<String> result = new ArrayList<>();
        backtrack("23", 0, new StringBuilder(), result);
        System.out.println(result);
    }

    private static final Map<Character, String> digitToLetters = new HashMap<>() {{
        put('2', "abc");
        put('3', "def");
        put('4', "ghi");
        put('5', "jkl");
        put('6', "mno");
        put('7', "pqrs");
        put('8', "tuv");
        put('9', "wxyz");
    }};

    private static void backtrack(String digits, int index, StringBuilder current, List<String> result) {
        if (index == digits.length()) {
            result.add(current.toString());
            return;

        }
        char num = digits.charAt(index);
        String letters = digitToLetters.get(num);
        for (char letter : letters.toCharArray()) {
            current.append(letter);
            backtrack(digits, index + 1, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }

}

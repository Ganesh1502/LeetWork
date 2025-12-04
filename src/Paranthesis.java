import java.util.ArrayList;
import java.util.List;

public class Paranthesis {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, String current, int open, int close, int max) {
        // If the current string reaches the maximum length (2 * n), it's a valid combination
        if (current.length() == max * 2) {
            result.add(current);
            return;
        }

        // Add an open parenthesis if we haven't reached the limit
        if (open < max) {
            backtrack(result, current + "(", open + 1, close, max);
        }

        // Add a close parenthesis if it doesn't exceed the number of open parentheses
        if (close < open) {
            backtrack(result, current + ")", open, close + 1, max);
        }
    }

    public static void main(String []args){
        Paranthesis paran = new Paranthesis();
        int n=3;
        System.out.println(paran.generateParenthesis(n));
    }
}

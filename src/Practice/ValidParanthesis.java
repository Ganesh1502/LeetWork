package Practice;

import java.util.ArrayList;
import java.util.List;

public class ValidParanthesis {
    public static void main(String[] args) {
        List<String> result = new ArrayList<>();
        paranthsisCreation(3, 0, 0, "", result);
        System.out.println(result.toString());
    }

    public static void paranthsisCreation(int n, int openBrac, int closedBrac, String ans, List<String> result) {
        if (ans.length() == n*2) {
            result.add(ans);
        }

        if (openBrac < n) {
            paranthsisCreation(n, openBrac + 1, closedBrac, ans + "(", result);
        }
        if (closedBrac < openBrac) {
            paranthsisCreation(n, openBrac, closedBrac + 1, ans + ")", result);
        }
    }
}

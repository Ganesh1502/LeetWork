package recurssion;

import java.util.ArrayList;
import java.util.List;

public class ValidParanthesis {
    public static void main(String[] args) {
        List<String> results = new ArrayList<>();
        generate(3, 0, 0, results, new StringBuilder());
        System.out.println(results);
    }

    public static void generate(int n, int open, int close, List<String> results, StringBuilder str) {
        if (str.length() == 2 * n) {
            results.add(str.toString());
            return;
        }
        if (open < n) {
            str.append('(');
            System.out.println(str.toString());
            generate(n, open + 1, close, results, str);
            str.deleteCharAt(str.length() - 1);
            System.out.println("Deleted" + str.toString());
        }
        if (close < open) {
            str.append(')');
            System.out.println(str.toString());
            generate(n, open, close + 1, results, str);

            str.deleteCharAt(str.length() - 1);
            System.out.println("Deleted" + str.toString());
        }
    }
}

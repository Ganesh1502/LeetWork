package Practice;

import java.util.ArrayList;
import java.util.List;

public class SubsetsPractice {
    public static void main(String[] args) {
        char[] arr = {'a', 'b', 'c' };
        List<List<Character>> results = new ArrayList<>();
        subsets(arr, 0, new ArrayList<>(), results);
        System.out.println(results.toString());
    }

    public static void subsets(char[] arr, int index, List<Character> current, List<List<Character>> results) {
        if (index == arr.length) {
            results.add(new ArrayList<>(current));
            return;
        }
        current.add(arr[index]);
        subsets(arr, index + 1, current, results);
        current.removeLast();
        subsets(arr, index + 1, current, results);
    }
}

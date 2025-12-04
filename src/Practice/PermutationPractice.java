package Practice;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.List;

public class PermutationPractice {
    public static void main(String[] args) {
        char[] arr = {'a', 'b', 'c' };
        List<List<Character>> results = new ArrayList<>();
        generatePermutes(arr, 0, results, new ArrayList<>());
        System.out.println(results.toString());
    }

    public static void generatePermutes(char[] arr, int index, List<List<Character>> results, List<Character> current) {
        if (index == arr.length) {
            results.add(new ArrayList<>(current));
        }
        for (int i = 0; i < arr.length; i++) {
            if (!current.contains(arr[i])) {
                current.add(arr[i]);
                generatePermutes(arr, index + 1, results, current);
                current.removeLast();
            }
        }
    }
}
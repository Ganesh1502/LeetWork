package Practice;

import java.util.ArrayList;
import java.util.List;

public class Permutate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<List<Integer>> result = new ArrayList<>();
        perms(arr, result, new ArrayList<Integer>());
        System.out.println(result.toString());

    }

    public static void perms(int[] arr, List<List<Integer>> result, List<Integer> current) {

        if (current.size() == arr.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            if (!current.contains(arr[i])) {
                current.add(arr[i]);
                perms(arr, result, current);
                current.removeLast();
            }
        }
    }
}

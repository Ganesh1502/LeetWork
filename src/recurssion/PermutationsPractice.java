package recurssion;

import java.util.ArrayList;
import java.util.List;

public class PermutationsPractice {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<List<Integer>> result = new ArrayList<>();

        permute(arr, result, new ArrayList<>());
        System.out.println(result);
    }

    private static void permute(int[] arr, List<List<Integer>> result, List<Integer> current) {
        if (current.size() == arr.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int val : arr) {
            if (current.contains(val)) {
                continue;
            }
            current.add(val);
            permute(arr, result, current);
            current.removeLast();
        }
    }
}

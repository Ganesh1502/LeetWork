package recurssion;

import java.util.ArrayList;
import java.util.List;

public class SubsetsPractice {
    public static void main(String[] args) {
        List<List<Integer>> result = new ArrayList<>();

        int[] arr = {1, 2, 3};
        subsGenerate(arr, result, new ArrayList<>(), 0);
        System.out.println(result);
    }

    private static void subsGenerate(int[] arr, List<List<Integer>> result, List<Integer> current, int start) {

//        if (current.size() == arr.length) {
//            result.add(new ArrayList<Integer>(current));
//            return;
//        }
        result.add(new ArrayList<>(current));
        for (int i = start; i < arr.length; i++) {

            if (current.contains(arr[i])) {
                continue;
            }
            current.add(arr[i]);
//            result.add(new ArrayList<>(current));
            subsGenerate(arr, result, current, i + 1);
            current.removeLast();
        }
    }
}

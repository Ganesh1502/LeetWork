package Practice;

import java.util.ArrayList;
import java.util.List;

public class SubsetsPowerSet {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<List<Integer>> results = new ArrayList<>();
        backTrack(arr, results, new ArrayList<Integer>(), 0);
        System.out.println(results);
    }

    static void backTrack(int[] arr, List<List<Integer>> results, List<Integer> current, int index) {

        results.add(new ArrayList<>(current));
        for (int i = index; i < arr.length; i++) {
            if(current.contains(arr[i])) continue;
            current.add(arr[i]);
            backTrack(arr, results, current, index + 1);
            current.removeLast();
        }
    }
}

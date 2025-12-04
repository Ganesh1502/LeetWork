//Given an integer array nums that may contain duplicates, return all possible
//        subsets
//        (the power set).
//
//        The solution set must not contain duplicate subsets. Return the solution in any order.
//
//
//
//        Example 1:
//
//        Input: nums = [1,2,2]
//        Output: [[],[1],[1,2],[1,2,2],[2],[2,2]]

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetsII {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(results, new ArrayList<>(), nums, 0);
        return results;
    }

    public static void backtrack(List<List<Integer>> results, List<Integer> temp, int[] num, int start) {

        if (results.contains(temp)) {
            return;
        }
        results.add(new ArrayList<>(temp));
        for (int i = start; i < num.length; i++) {
            temp.add(num[i]);
            backtrack(results, temp, num, i + 1);
            temp.remove(temp.size() - 1);
        }
    }

    public static void main(String args[]) {
        SubsetsII sb = new SubsetsII();
        int[] nsb = {4, 4, 4, 1, 4};
        System.out.println(sb.subsets(nsb));
    }
}

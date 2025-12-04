import java.util.ArrayList;
import java.util.List;

//        Given an integer array nums of unique elements, return all possible
//        subsets
//        (the power set).
//        The solution set must not contain duplicate subsets. Return the solution in any order.
//        ---------------------------------------------------------------------------------------
//        Input: nums = [1,2,3]
//        Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]


public class SubSets78 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        backtrack(results, new ArrayList<>(), nums, 0);
        return results;
    }

    public static void backtrack(List<List<Integer>> results, List<Integer> temp, int[] num, int start) {

        results.add(new ArrayList<>(temp));
        for (int i = start; i < num.length; i++) {
            if(temp.contains(num[i])){
                continue;
            }
            temp.add(num[i]);
            backtrack(results, temp, num, i + 1);
            temp.remove(temp.size() - 1);
        }

    }

    public static void main(String args[]) {
        SubSets78 sb = new SubSets78();
        int[] nsb = {1, 1, 2};
        System.out.println(sb.subsets(nsb));
    }
}

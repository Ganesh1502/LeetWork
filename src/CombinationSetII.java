//40. Combination Sum II
//        Given a collection of candidate numbers (candidates) and a target number (target), find all unique combinations in candidates where the candidate numbers sum to target.
//
//        Each number in candidates may only be used once in the combination.
//        Note: The solution set must not contain duplicate combinations.
//        Example 1:
//
//        Input: candidates = [10,1,2,7,6,1,5], target = 8
//        Output:
//        [
//        [1,1,6],
//        [1,2,5],
//        [1,7],
//        [2,6]
//        ]

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSetII {

    public List<List<Integer>> combinationSet(int[] nums, int target) {
        List<List<Integer>> resultList = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(resultList, new ArrayList<>(), nums, target, 0);
        return resultList;
    }

    public static void backtrack(List<List<Integer>> resultList, ArrayList temp, int[] nums, int target, int start) {
        if (target < 0) {
            return;
        }
        if (target == 0) {
            resultList.add(new ArrayList<>(temp));
        }

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            temp.add(nums[i]);
            backtrack(resultList, temp, nums, target - nums[i], i+1);
            temp.remove(temp.size()-1);

        }
    }

    public static void main(String args[]){
        CombinationSetII sec = new CombinationSetII();
        int[] num = {10,1,2,7,6,1,5};
        System.out.println(sec.combinationSet(num, 8));
    }
}

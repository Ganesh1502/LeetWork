package recurssion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubSetsBackTrack {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 3};
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        System.out.println(result);
    }

    public static void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
//        if(start==nums.length){
//            result.add(new ArrayList<>(current));
//            return;
//        }
        result.add(new ArrayList<>(current));
        Arrays.sort(nums);
//        System.out.println(result);

        for (int i = start; i < nums.length; i++) {
//            if(current.contains(nums[i])){continue;}
            if (i > start && nums[i] == nums[i - 1]) continue;
            current.add(nums[i]);                 // make a choice
            System.out.println(current);
            backtrack(nums, i + 1, current, result); // move to next step recursively
            System.out.println(current + "Result: " + result);
            current.removeLast();   // undo the choice (backtrack)
            System.out.println(current);
        }
    }
}

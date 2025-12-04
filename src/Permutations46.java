import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Permutations46 {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        // Convert the array to a list for easier manipulation
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }

        // Start the backtracking process
        backtrack(list, 0);
        return result;
    }

    private void backtrack(List<Integer> list, int start) {
        // If we've reached the end of the list, add the current permutation to the result
        if (start == list.size()) {
            result.add(new ArrayList<>(list)); // Make a copy of the list
            return;
        }

        // Iterate over the list and swap elements to generate permutations
        for (int i = start; i < list.size(); i++) {
            // Swap the current element with the element at the 'start' index
            Collections.swap(list, start, i);

            // Recurse with the next starting index
            backtrack(list, start + 1);

            // Backtrack by swapping the elements back
            Collections.swap(list, start, i);
        }
    }

    public static void main(String[] args) {
        Permutations46 solution = new Permutations46();
        int[] nums = {1, 2, 3};
        List<List<Integer>> permutations = solution.permute(nums);
        System.out.println(permutations);
    }

}

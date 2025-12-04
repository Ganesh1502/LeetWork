import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeDigitsInArray {
    public static void main(String[] args) {
        int[] nums = {1,2,3,3,4,5,6};
        addToTarget(nums, 12);
    }

    public static void addToTarget(int[] nums, int target) {

        List<List<Integer>> results = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == target) {
                    results.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while(left<right && nums[left]==nums[left+1]) left++;
                    while(left<right && nums[right]==nums[right-1]) right--;
                    left++;
                    right--;
                }
                if (sum > target) {
                    right--;
                } else {
                    left++;
                }

            }

        }
        for (List<Integer> trips : results) {
            System.out.println(trips);
        }
    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllMissingNUmber {
    public static void main(String[] args) {
        int[]nums = {4,3,2,7,8,2,3,1};
        System.out.println(findDisappearedNumbers(nums).toString());
    }

    public static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static List<Integer> findDisappearedNumbers(int[] nums) {

        int i = 0;
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;
            if (nums[i] >= 1 && nums[i] <= nums.length && nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            }
            else{
                i++;
            }
        }


        List<Integer> result = new ArrayList<Integer>();
        System.out.println(Arrays.toString(nums));
        for(int j=0; j<nums.length; j++){
            if(nums[j]!=j+1){
                result.add(j+1);
            }
        }
        return result;
    }
}


import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] nums = {4, 3, 1, 8, 2, 6, 5, 7};
        selSort(nums);
    }

    public static void selSort(int[] nums) {
        for (int k = 0; k < nums.length - 1; k++) {
            int min = nums[k];
            int index = k;
            int temp = 0;
            for (int i = k + 1; i < nums.length; i++) {
                if (min > nums[i]) {
                    min = nums[i];
                    index = i;
                }
            }
            if (index != k) {
                temp = nums[k];
                nums[k] = min;
                nums[index] = temp;
            }
        }
        System.out.println(Arrays.toString(nums));
    }

}

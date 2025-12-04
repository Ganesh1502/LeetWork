import java.util.Arrays;

public class ReaarangeArray {
    public static void main(String[] args) {

        int[] nums = {0,1,2,3,4};
        int[] index = {0,1,2,2,1};
        System.out.println(Arrays.toString(createTargetArray(nums, index)));
    }
    public static int[] createTargetArray(int[] nums, int[] index) {
        int[] target = new int[nums.length];
        int size = 0; // keeps track of number of valid elements in target

        for (int i = 0; i < nums.length; i++) {
            int insertIndex = index[i];
            int value = nums[i];

            // Shift elements to the right starting from the end to insert at insertIndex
            for (int j = size; j > insertIndex; j--) {
                target[j] = target[j - 1];
            }

            target[insertIndex] = value;
            size++;
        }

        return target;
    }
}

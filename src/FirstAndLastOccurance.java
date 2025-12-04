import java.util.Arrays;

public class FirstAndLastOccurance {
    public static int firstOccurrence(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int mid = 0;
        int ans = 0;

        while (low <= high) {
            mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                ans = mid;
                high = mid - 1;
            } else if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static int secondOccurrence(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int mid = 0;
        int ans = 0;

        while (low <= high) {
            mid = low + (high - low) / 2;
            if (target == nums[mid]) {
                ans=mid;
                low = mid + 1;
            } else if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static int[] getOccurences(int[] arr, int target) {
        int start = firstOccurrence(arr, target);
        int end = secondOccurrence(arr, target);
        return new int[]{start, end};
    }
    public static void main(String[] args){
        int[] arr={1,2,7,5,7,7,7,5};
        int target = 5;
        int[] values = (getOccurences(arr, target));
//        for(int val: values){
            System.out.print(Arrays.toString(values));
//        }
    }
}

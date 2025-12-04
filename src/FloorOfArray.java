public class FloorOfArray {
    public static int floorDetection(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int mid = 0;
        int ans = 0;

        while (low <= high) {
            mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return nums[mid];
            } else if (nums[mid] < target) {
                ans = nums[mid];
                low = mid + 1;
                mid = low + (high - low) / 2;

            } else if (nums[mid] > target) {
                high = mid - 1;
                mid = low + (high - low) / 2;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 5, 9, 10, 15};
        int target = 10;
        System.out.println(floorDetection(nums, target));
    }

}

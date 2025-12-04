public class CeilingFind {
    public static int ceiling(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int mid = 0;
        int ans =0;

        while (low <= high) {
            mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return nums[mid];
            } else if (nums[mid] > target) {
                ans = nums[mid];
                high = mid - 1;

            } else if (nums[mid] < target) {
                low = mid + 1;

            }

        }
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 5, 9, 10, 15};
        int target = 15;
        System.out.println(ceiling(nums, target));
    }

}

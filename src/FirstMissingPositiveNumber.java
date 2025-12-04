public class FirstMissingPositiveNumber {
    public static void main(String[] args) {
        int[] nums = {3,4,-1,1};
        System.out.println(firstMissingPositive(nums));
    }

    static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static int firstMissingPositive(int[] nums) {
        int i = 0;
        System.out.println(nums.length);
        while (i < nums.length) {
            if (nums[i] > 0 && nums[i]<nums.length && nums[i] != i && nums[i] != nums[nums[i]-1]) {
                swap(nums, i, nums[i]-1);
            }
            else{
                i++;
            }
        }
        for(int j=1; j<nums.length; j++){
            if(nums[j]!=j+1){
                return j+1;
            }
        }
        return -1;
    }
}

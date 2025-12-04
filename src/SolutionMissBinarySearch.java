class SolutionMissBinarySearch {
    public static int searchInsert(int[] nums, int target) {
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid = (low + high)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return low;
    }

    public static void main(String args[]){
        int[] num = {1,2,3,4,5,7};
        int target = 6;
        System.out.println(searchInsert(num, target));
    }
}

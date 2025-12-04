class RotatedSa {
    public int search(int[] nums, int target) {
        int pivot = findPivot(nums);
        int low =0;
        int high=nums.length-1;
        int mid=0;
        if(pivot == -1 )
        {
            low=0;
            high=nums.length-1;
        }
        else if(target<nums[low])
        {
            low=pivot+1;

        }
        else{
            low=0;
            high=pivot;
        }

        while(low<=high){
            mid = low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]>target){
                high=mid-1;
            }
            if(nums[mid]<target){
                low=mid+1;
            }
        }
        return -1;
    }

    public int findPivot(int [] nums){
        int low =0;
        int high =nums.length-1;
        int mid=0;
        while(low<=high){
            mid=low+(high-low)/2;
            if (mid < high && nums[mid] > nums[mid + 1]) {
                return mid;
            }
            if (mid > low && nums[mid] < nums[mid - 1]) {
                return mid - 1;
            }
            if (nums[low] >= nums[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String args[]){
        int[]nums= {3,1};
        RotatedSa sa = new RotatedSa();
        System.out.println(sa.search(nums, 3));
    }
}

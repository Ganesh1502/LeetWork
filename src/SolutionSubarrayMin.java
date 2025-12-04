public class SolutionSubarrayMin {

    public int numSubarrayProductLessThanK(int[] nums, int k) {

        int i = 0;
        int n = nums.length;
        int j = 0;
        int prod=1;
        int ans =0;

        while(j<n)
        {
            prod = prod*nums[j];
            while(prod>=k && i<=j)
            {
                prod/=nums[i];
                i++;
            }
            ans += j-i+1;
            j++;
        }
        return ans;
    }

    public static void main(String args[]){
        SolutionSubarrayMin sol = new SolutionSubarrayMin();
        int nums1[]={2, 25, 2, 12, 1, 1};
        int k1=10;
        System.out.println( sol.numSubarrayProductLessThanK(nums1, k1));
    }
}

package Practice;

import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int[]nums = {9,12,2,6,7};
        System.out.println(Arrays.toString(solution(nums, 8)));
    }

    public static int[] solution(int[] nums, int target){
        int[] res = new int[2];
        int i=0;
        while(i<nums.length-1){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i]>target){
                    i++;
                    continue;
                }
                if(nums[i]+nums[j]==target)
                    res= new int[]{i,j};
            }
            i++;
        }
        return res;
    }
}

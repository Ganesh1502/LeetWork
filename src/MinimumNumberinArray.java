import java.util.Arrays;

public class MinimumNumberinArray {
    public static void main(String[] args) {
        int[] val = {12,34,11,74,8};
        minValue(val);
    }

    static void minValue(int [] nums){

        /*
        The commented method uses the linerar search but uses O(n) with brut force
         */
//        for(int v: nums){
//            if(a>v){
//                a=v;
//            }
//        }
        Arrays.sort(nums);
        int a = nums[0];
        System.out.println(a);
    }
}

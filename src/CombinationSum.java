import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// lt39
public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        func(list, new ArrayList<>(), nums, target, 0);
        return list;
    }
    public void func (List<List<Integer>> list, List<Integer> temp, int [] nums, int remain, int start){
        if(remain<0){
            return;
        }
        if(remain ==0){
            list.add(new ArrayList<>(temp));
        }
        for(int i= start; i<nums.length; i++){
            temp.add(nums[i]);
//            System.out.println(temp);
            func(list, temp, nums, remain - nums[i], i);
            temp.remove(temp.size() - 1);
//            System.out.println(temp.size());
//            System.out.println("content in" + temp);
        }
    }

    public static void main(String args[]){
        CombinationSum coms = new CombinationSum();
        int[] numms = {2,3,6,7};
        int targs = 7;
        System.out.println(coms.combinationSum(numms, targs));
    }

}

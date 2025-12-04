import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CominationPrac {

    // lt39
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> resultList = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(resultList, new ArrayList<>(), target, nums, 0);
        return resultList;
    }

    public void backtrack(List<List<Integer>> resultList, ArrayList temp, int target, int[] num, int start){
      if(target<0){
          return;
      }
      if(target==0){
          resultList.add(new ArrayList<>(temp));
      }
      for(int i=start; i<num.length;i++ ){
          temp.add(num[i]);
          backtrack(resultList,temp, target - num[i], num, i);
          temp.remove(temp.size()-1);
      }
    }
    public static void main(String args[]) {
        CominationPrac coms = new CominationPrac();
        int[] numms = {2, 3, 6, 7};
        int targs = 7;
        System.out.println(coms.combinationSum(numms, targs));
    }

}
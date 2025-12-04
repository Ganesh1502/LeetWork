import java.util.ArrayList;
import java.util.List;

public class PermutationsAndCombinations {
public List<List<Integer>> permute(int[] nums){
    List<List<Integer>> resultList = new ArrayList<>();
    backtrack(resultList, new ArrayList<>(), nums);
    return resultList;
}

public static void backtrack(List<List<Integer>> resultList, ArrayList tempList, int[]nums){
    if(tempList.size()==nums.length){
        resultList.add(new ArrayList<>(tempList));
        return;
    }
    for(int i=0; i<nums.length; i++){
        if(tempList.contains(nums[i])){
            continue;
        }
        tempList.add(nums[i]);
        backtrack(resultList, tempList, nums);
        tempList.remove(tempList.size()-1);
    }
}

public static void main(String args[]){
    PermutationsAndCombinations sol = new PermutationsAndCombinations();
    int[]num = {1,2,3};
    System.out.println(sol.permute(num));
}

    }



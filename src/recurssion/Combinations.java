package recurssion;

import java.util.ArrayList;
import java.util.List;

public class Combinations {
    public static void main(String[] args) {
        List<List<Integer>> result = new ArrayList<>();

        backTrack(new ArrayList<>(), 1, 4, 2, result);
        System.out.println(result);
    }

    private static void backTrack(List<Integer> current, int start, int n, int k, List<List<Integer>> result){
        if(current.size()==k){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=start; i<=n; i++){
            current.add(i);
            backTrack(current, i+1, n, k, result);
            current.removeLast();
        }
    }
}

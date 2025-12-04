package recurssion;

import java.util.ArrayList;
import java.util.List;

public class SubSequenceDebugger {
    public static void main(String[] args) {

    }

    public static void subsets(int[]arr, ArrayList<Integer> list, int index){
        if(index==arr.length){
            System.out.println(list);
            return;
        }
        List<List<Integer>> counter = new ArrayList<>();
        counter.add(new ArrayList<Integer>());
    }
}

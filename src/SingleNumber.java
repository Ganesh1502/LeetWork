import java.util.*;

public class SingleNumber {
    public static void main(String[] args) {
        int[] num = {0, 1, 0, 1, 0, 1,1, 99};
        System.out.println(singleNumber(num));
    }

    public static int singleNumber(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int n: nums){
            map.put(n, map.getOrDefault(n, 0)+1);
        }
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            if(entry.getValue()==1){
                return entry.getKey();
            }
        }
        return -1;
    }
}


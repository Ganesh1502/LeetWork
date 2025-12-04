import java.util.*;

public class InterviewSolution {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 4};
        duplicateRemoval(arr);
    }

    public static void duplicateRemoval(int[] arr) {
        List<Integer> result = new ArrayList<>();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            if (i <= arr.length - 1) {
                if(i==arr.length-1){
                    result.add(arr[i]);
                }
                else if (arr[i] != arr[i + 1]) {
                    result.add(arr[i]);
                }
            }
        }

        int[] ress = result.stream().mapToInt(Integer::intValue).toArray();

        for(int n: ress){
            System.out.println(n);
        }
//        for (Integer n : result) {
//            System.out.println(n);
//        }


        for (int j = 0; j < result.size(); j++) {
            if (result.get(j)%2==0) {
                System.out.println("the number is even" + result.get(j));
            } else {
                System.out.println("The number is odd" + result.get(j));
            }
        }
    }
}




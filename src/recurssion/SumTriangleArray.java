package recurssion;

import java.util.ArrayList;
import java.util.List;

public class SumTriangleArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        sumTriangle(arr, new ArrayList<Integer>(), 0);

    }

    public static void sumTriangle(int[] arr, List<Integer> current, int index) {
        if (index == arr.length - 1) {
            System.out.println(current);
//            arr= current.toArray();
            return;
        }
        for (int i = index; i < arr.length - 1; i++) {
            current.add(arr[index] + arr[index + 1]);
            sumTriangle(arr, current, index + 1);
        }

    }
}

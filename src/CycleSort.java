import java.util.Arrays;

public class CycleSort {
    public static void main(String[] args) {
        int[] arr = {3,5,4,2,1};
        cycleSort(arr);

    }

    public static void cycleSort(int[] arr) {
for(int i=0; i<arr.length;){
    if(arr[i]!=i+1){
        swap(arr, i, arr[i]-1);
    }
    else{
        i++;
    }
}
        System.out.println(Arrays.toString(arr));
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }
}

import java.util.Arrays;

public class NonRepeatingNumber {

    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 2, 4, 5, 1, 6};
        System.out.println(nonRepeatingNumber(arr));
    }

    public static int start = 0;

    public static int nonRepeatingNumber(int[] arr) {
        Arrays.sort(arr);

        while (start < arr.length) {
            if(start==arr.length-1){
                return arr[start];
            }
           else if (arr[start] != arr[start+1]) {
                return arr[start];
            } else {
                start = start + 2;
            }
        }
        return -1;
    }

}

public class RecursionSumArray {
    public static int sumOfArray(int[] arr, int i) {
        if (i == arr.length) {
            return 0;
        } else {
            return arr[i] + sumOfArray(arr, i+1);
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int i = 0;
        int sum = sumOfArray(arr, i);
        System.out.println("Sum of array elements: " + sum);
    }
}
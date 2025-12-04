public class FindSortedArray {
    public static void main(String args[]) {
        if(isSorted(new int[]{1, 2, 3, 8, 4, 5}, 0)){
            System.out.println("sorted");
        }
        else {
            System.out.println("not sorted");
        }
    }

    public static boolean isSorted(int[] arr, int i) {

        if (i == arr.length - 1) {
            return true;
        }
        if (arr[i] > arr[i + 1]) {
            return false;
        }
        if (arr[i] < arr[i + 1]) {
            i = i + 1;

        }
        return isSorted(arr, i);
    }

}

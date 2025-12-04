public class BinarySearchRecursion {
    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 3, 8, 12, 14, 16};
        int target = 19;
        int s = 0;
        int e = arr.length - 1;
        System.out.println(recurseBinarySearch(arr, s, e, target));
    }

    public static int recurseBinarySearch(int[] arr, int s, int e, int target) {
if(s>e){
    return -1;
}
            int mid = s + (e - s) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
            return recurseBinarySearch(arr, s, e, target);


    }
}



public class ReverseArray {

    public void reverse(int[] arr, int start, int end) {

        if (start >= end) {
            return;
        }

        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        reverse(arr, start + 1, end - 1);
    }

    public static void main(String[] args) {
        ReverseArray ra = new ReverseArray();
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Original Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // Reverse the array
        ra.reverse(arr, 0, arr.length - 1);

        System.out.println("\nReversed Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

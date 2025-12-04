public class BubbleSortLoop {

    // Method to perform Bubble Sort using a loop
    public static void bubbleSort(int[] array, int n) {
        int pass = 0;
        for (pass = 0; pass < n - 1; pass++) {
            boolean isSwapped = false;
            for (int i = 0; i < n - 1- pass; i++) {
                if (array[i] > array[i + 1]) {
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                    isSwapped = true;
                }
            }
            if (!isSwapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] array = {1,3,2,4,6, 5};
//        int[] array = {1, 2, 3, 4, 5, 6};
        System.out.println("Original Array:");
        printArray(array);

        bubbleSort(array, array.length);

        System.out.println("\nSorted Array:");
        printArray(array);
    }

    // Utility method to print an array
    private static void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

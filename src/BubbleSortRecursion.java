public class BubbleSortRecursion {

    // Recursive method to perform Bubble Sort
    public static void bubbleSort(int[] array, int n) {
        // Base case: If the size of the array is 1, it is already sorted
        if (n == 1) {
            return;
        }

        // One pass of bubble sort. After this, the largest element will be at the end
        for (int i = 0; i < n - 1; i++) {
            if (array[i] > array[i + 1]) {
                // Swap adjacent elements if they are in the wrong order
                int temp = array[i];
                array[i] = array[i + 1];
                array[i + 1] = temp;
            }
        }

        // Largest element is fixed, now sort the rest of the array
        bubbleSort(array, n - 1);
    }

    public static void main(String[] args) {
        int[] array = {64, 34, 25, 12, 22, 11, 90};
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

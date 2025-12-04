//Given an integer n, return any array containing n unique integers such that they add up to 0.
//
//
//
//        Example 1:
//
//        Input: n = 5
//        Output: [-7,-1,1,3,4]
//        Explanation: These arrays also are accepted [-5,-1,1,2,3] , [-3,-1,2,-2,4]

public class UniqueIntegersSumZero {
    public static int[] sumZero(int n) {
        int[] result = new int[n];
        int value = 1;

        // Fill the array with pairs of integers (-value, value)
        for (int i = 0; i < n / 2; i++) {
            result[i] = value;
            result[n - 1 - i] = -value;
            value++;
        }

        // If n is odd, include 0 in the array
        if (n % 2 != 0) {
            result[n / 2] = 0;
        }

        return result;
    }

    public static void main(String[] args) {
        int n = 6; // Example input
        int[] result = sumZero(n);

        // Print the result
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}


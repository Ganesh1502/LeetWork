import java.util.HashMap;
import java.util.Map;

public class SolutionNofNiceSubarrays {
    public int numberOfSubarrays(int[] nums, int k) {
        // To track the frequency of prefix sums
        Map<Integer, Integer> prefixSum = new HashMap<>();
        prefixSum.put(0, 1); // Initialize with a zero prefix

        int oddCount = 0;  // To count the number of odd numbers encountered
        int result = 0;

        for (int num : nums) {
            // Increment oddCount if the current number is odd
            if (num % 2 != 0) {
                oddCount++;
            }

            // Check if there's a prefix with (oddCount - k)
            if (prefixSum.containsKey(oddCount - k)) {
                result += prefixSum.get(oddCount - k);
            }

            // Add the current oddCount to the prefix sum map
            prefixSum.put(oddCount, prefixSum.getOrDefault(oddCount, 0) + 1);
        }

        return result;
    }
    public static void main(String[] args) {
        SolutionNofNiceSubarrays solution = new SolutionNofNiceSubarrays();

        // Test case 1
        int[] nums1 = {1, 2, 4, 4,4};
        int k1 = 3;
        System.out.println("Test Case 1: " + solution.numberOfSubarrays(nums1, k1));
    }
}

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatingOrgOrder {


    public static void main(String[] args) {

    }




    public static int nonRepeatingNumber(int[] arr) {
        Map<Integer, Integer> frequencyMap = new LinkedHashMap<>();

        // Step 1: Build frequency map while preserving insertion order
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Step 2: Iterate to find the first number with frequency 1
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return -1; // If no non-repeating number found
    }
}


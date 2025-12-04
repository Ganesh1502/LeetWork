package recurssion;

import java.util.ArrayList;

public class PermutationRecursion {
    static int i = 0;

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        permute(arr, new ArrayList<Integer>(), 0);
    }

    private static void permute(int[] arr, ArrayList<Integer> currentPath, int depth) {
        // Print current recursion call info (indent based on depth for tree visualization)
        System.out.println(" ".repeat(depth * 4) + "permute called with currentPath: " + currentPath);

        if (arr.length == currentPath.size()) {
            i++;
            System.out.println(" ".repeat(depth * 4) + i + ". Permutation found: " + currentPath);
            return;
        }

        for (int num : arr) {
            if (currentPath.contains(num))
                continue; // skip already used number

            currentPath.add(num);

            // Recursive call with increased depth
            permute(arr, currentPath, depth + 1);

            // Backtrack
            currentPath.remove(currentPath.size() - 1);
        }
    }
}

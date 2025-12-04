public class FindInMountainArray {
    static int[] mountainArr = {1, 2, 3, 4, 5, 3, 1};
    static int target = 3;
    static int peek = peekElement(mountainArr);

    public static int findInMountainArray(int target, int[] mountainArr) {
       int st =  findFirstOccurance(target, mountainArr);
       int end = findSecondOccurance(target, mountainArr);
       return Math.min(st, end);
    }

    public static int findFirstOccurance(int target, int[] mountainArr) {
        int low = 0;
        int high = peek;
        int mid = 0;
        int firstOccurence = 0;
        while (low <= high) {
            mid = low + (high - low) / 2;

            if (mountainArr[mid] == target) { // Check if the target is found
                return mid; // Return the index of the target
            } else if (mountainArr[mid] > target) {
                high = mid - 1; // Move left
            } else {
                low = mid + 1; // Move right
            }
        }
        return -1;
    }

    public static int findSecondOccurance(int target, int[] mountainArr) {
        int low = peek;
        int high = mountainArr.length;
        int mid = 0;

        while (low <= high) {
            mid = low + (high - low) / 2;

            if (mountainArr[mid] == target) { // Check if the target is found
                return mid; // Return the index of the target
            } else if (mountainArr[mid] > target) {
                high = mid - 1; // Move left
            } else {
                low = mid + 1; // Move right
            }
        }
        return -1;

    }

    public static int peekElement(int[] mountainArr) {
        int low = peek;
        int high = mountainArr.length;
        int mid = 0;
        while (low <= high) {
            mid = low + (high - low) / 2;
            if (mountainArr[mid] > target) {
                high = mid-1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        System.out.println(findInMountainArray(target, mountainArr));
    }
}

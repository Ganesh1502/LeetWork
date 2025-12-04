import java.util.ArrayList;
import java.util.List;

public class recursiveLinearSearch {
    public static void main(String[] args) {
        List temp = new ArrayList<>();
        temp = findAllIndex(new int[]{1, 3, 4, 4, 5}, 4, 0, new ArrayList<>());
        if (temp.isEmpty()) {
            System.out.println("notFound");
        }
        System.out.println(temp);
    }

    public static int findTarget(int[] nums, int target, int i) {
        if (nums[i] == target) {
            return i;
        }
        if (nums[i] > nums.length - 1) {
            return -1;
        }
        return findTarget(nums, target, i + 1);
    }

    //    public static List list = new ArrayList<>();
    public static List findAllIndex(int[] nums, int target, int i, List<Integer> list) {

        if (nums[i] == target) {
            list.add(i);
        }
        if (nums[i] > nums.length - 1) {
            return list;
        }
        return findAllIndex(nums, target, i + 1, list);
    }

    public static ArrayList<Integer> findAllIndex1(int[] nums, int target, int i) {
        ArrayList<Integer> list = new ArrayList<>();
        if (nums[i] == target) {
            list.add(i);
        }
        if (nums[i] > nums.length - 1) {
            return list;
        }
        ArrayList<Integer> answer = findAllIndex1(nums, target, i + 1);
        list.addAll(answer);
        return list;
    }
}

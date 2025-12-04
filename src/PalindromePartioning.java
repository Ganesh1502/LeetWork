import java.util.ArrayList;
import java.util.List;

public class PalindromePartioning {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList();
        int start = 0;
        backtrack(result, new ArrayList<>(), s, start);
        return result;
    }

    public void backtrack(List<List<String>> resultList, List<String> tempList, String s, int start) {
        if (start == s.length()) {
            resultList.add(new ArrayList<>(tempList));
        }
        for(int end = start; end<s.length(); end ++){
            if(isPalindrome(s, start, end)){
                tempList.add(s.substring(start, end+1));
                backtrack(resultList, tempList, s, end+1);
                tempList.remove(tempList.size()-1);
            }
        }
    }

    public static boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String args[]) {
        PalindromePartioning palinPartition = new PalindromePartioning();
        System.out.println(palinPartition.partition("BOBO"));
    }
}


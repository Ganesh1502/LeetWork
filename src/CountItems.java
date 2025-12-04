import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountItems {
    public static void main(String[] args) {
        List<List<String>> items = new ArrayList<>();
        items.add(Arrays.asList("phone","blue","pixel"));
        items.add(Arrays.asList("computer","silver","lenovo"));
        items.add(Arrays.asList("phone","gold","iphone"));
        String ruleKey = "color";
        String ruleValue = "silver";

        System.out.println(countMatches(items, ruleKey, ruleValue));
    }

    public static int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int index = 0;

        if (ruleKey.equals("color")) {
            index = 1;
        } else if (ruleKey.equals("name")) {
            index = 2;
        }

        int count = 0;
        int sno=0;
        for (List<String> item : items) {
            System.out.println(sno + " " + item.get(index));
            sno++;
            if (item.get(index).equals(ruleValue)) {
                count++;
            }
        }

        return count;
    }
}

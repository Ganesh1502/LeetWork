package Strings;

import java.util.Arrays;

public class Inclusions {
    public static void main(String[] args) {

    }
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        int[] count1 = new int[26];
        int[] count2 = new int[26];

        for (char c : s1.toCharArray()) {
            count1[c - 'a']++;
        }

        int window = s1.length();

        for (int i = 0; i < s2.length(); i++) {
            count2[s2.charAt(i) - 'a']++;

            // If window exceeds size, remove the leftmost char
            if (i >= window) {
                count2[s2.charAt(i - window) - 'a']--;
            }

            // Compare arrays
            if (Arrays.equals(count1, count2)) {
                return true;
            }
        }

        return false;
    }

}

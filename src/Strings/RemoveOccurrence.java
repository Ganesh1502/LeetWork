package Strings;

public class RemoveOccurrence {
    public static void main(String[] args) {
        String s = "daabcbaabcbc";
        String part = "abc";
        System.out.println(removeOccurrences(s, part));
    }

    public static String removeOccurrences(String s, String part) {
        StringBuilder sb = new StringBuilder(s);
        int index = sb.indexOf(part); // find first occurrence

        while (index != -1) { // while part exists
            sb.delete(index, index + part.length()); // remove it
            index = sb.indexOf(part); // recheck from start
        }

        return sb.toString();
    }
}

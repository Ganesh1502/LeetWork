public class StringDefang {
    public static void main(String[] args) {
        String address = "200.23.12";
        defangString(address);
    }

    public static void defangString(String address) {

        StringBuilder sb = new StringBuilder(address);
        for (int i = 0; i < address.length(); i++) {
            if (sb.charAt(i) == '.') {
                sb.insert(i, '[');
//                i++;
                sb.insert(i + 2, ']');
                i+=2;
            }


        }
        System.out.println(sb);
    }
}

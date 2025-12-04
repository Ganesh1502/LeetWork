public class RepCountInt {

    public static void main(String[] args) {
        int n = 123476787;
        int count =0;
        String ch = Integer.toString(n);
        for(int i=0; i< ch.length();i++){
            for(int x =i+1; x<ch.length(); x++)
            if (ch.charAt(i)==ch.charAt(x)) {
                count++;
            }
        }
        System.out.println(count);

    }
}


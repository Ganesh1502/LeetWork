public class PalindromeCheck {
    public static boolean isPalindrome(String pal, int low, int high){

        if(low>=high){
            return true;
        }
        if(pal.charAt(low)!=pal.charAt(high)){
            return false;
        }
        return isPalindrome(pal, low+1, high-1);
    }

    public static void main (String args[]){
        String palinds = "VeeV";
        int h= palinds.length()-1;
       System.out.println(isPalindrome(palinds, 0, h));
    }

}

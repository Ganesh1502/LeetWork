public class sqrtOfNumber {
    public static void main(String[] args) {
        srt(7);
    }

    public static void srt(int target){
        if(target<2){
            System.out.println(target);
        }
        int low=1;
        int high = target/2;
        int mid = 0;
        int ans = 0;
        while(low<=high){
            mid = low + (high - low)/2;
            if(mid*mid <= target){
                ans=mid;
            }
            if(mid<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        System.out.println(ans);
    }
}

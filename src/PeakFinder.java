import java.util.Arrays;

public class PeakFinder {

    public static int peakIndexInMountainArray(int[] arr) {
        int low = 0;
        int high = arr.length;
        int mid=0;
        while(low<high){
            mid = low+(high-low)/2;
            if(arr[mid]>arr[mid+1] ){
               high=mid;
                }
           else{
               low=mid+1;
            }

        }
        return low;
    }

    public static void main(String[] args) {
        int[] arr = {0,2,1,0};
        System.out.println(peakIndexInMountainArray(arr));
    }
}


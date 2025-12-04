public class ReverseArrayRecursion {
    public static void reverseArray(int arr[], int low, int high){
        int temp=0;//temp variable for swapping
        if(low>=high){
            return;
        }
        else {
            temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            reverseArray(arr, low + 1, high - 1);
        }
    }
    public static void main (String args[]){
        int ars[]= {21,22,23,24};
        int l =0;
        int h=ars.length-1;
        reverseArray(ars, l, h);
        for (int x : ars) {
            System.out.println(x);
        }
    }
}

public class EvenDigitsInArray {
}


class Solution {
    public int findNumbers(int[] nums) {

            int count =0;
            int eventCount=0;
            for(int i=0;i<nums.length; i++){
                int a = nums[i];
                while(a!=0){
                    a=a/10;
                    count++;
                }
                if(count %2==0){
                    eventCount = eventCount+1;
                }

            }
            return eventCount;
    }
}
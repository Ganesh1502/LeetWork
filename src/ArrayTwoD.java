import java.util.Arrays;

public class ArrayTwoD {
    public static void main(String[] args) {
        int[][] secondArray = {{1, 2,3, 3}, {3, 2, 4}, {5, 6, 3,5}};

        /*
        Traditional for loop
        first loops through the row
        with nested for loop for each row the column is iterated.
         */

//        for (int row = 0; row < secondArray.length; row++) {
//            for (int col = 0; col < secondArray[row].length; col++) {
//                System.out.print(secondArray[row][col]+ " ");
//            }
//            System.out.println("");
//        }

        //enhanced for loop
        // print array of array (every 2 dimension array is an array of array)
        for(int[] sedArray: secondArray){
            System.out.println(Arrays.toString(sedArray));
        }
    }
}

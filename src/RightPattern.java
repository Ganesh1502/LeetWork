public class RightPattern {
    public static void main(String[] args) {
//        increaingNumber();
//        printInvertedright();
        equiTriangle();
    }

    public static void increaingNumber(){
        for(int i=1; i<5; i++){
            for(int x=1; x<=i; x++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    public static void printInvertedright(){
        for(int i=5; i>0; i--){
            for(int x=0; x<i; x++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    public static void equiTriangle(){
        int space = 5; // Start with the maximum number of spaces needed

        for (int i = 0; i <= 5; i++) {
            // Print spaces
            for (int z = 0; z < space; z++) {
                System.out.print(" ");
            }

            // Print stars
            for (int x = 0; x < i; x++) {
                System.out.print("* ");
            }

            space--; // Reduce the number of spaces for the next row
            System.out.println(); // Move to the next line
        }
    }
}

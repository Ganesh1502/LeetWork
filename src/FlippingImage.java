import java.util.Arrays;

public class FlippingImage {
    public static void main(String[] args) {
        int[][] image = {{1,1,0},{1,0,1},{0,0,0}};
        System.out.println(Arrays.deepToString(flipAndInvertImage(image)));
    }
    public static int[][] flipAndInvertImage(int[][] image) {
        int rows = image.length;
        int cols = image[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < (cols + 1) / 2; j++) {
                // Swap and invert in one step
                int temp = image[i][j] ^ 1;
                System.out.println(temp);
                image[i][j] = image[i][cols - 1 - j] ^ 1;
                image[i][cols - 1 - j] = temp;
            }
        }
        return image;
    }
}

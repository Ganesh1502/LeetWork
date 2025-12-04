public class SqtRootManual {
    public static void main(String[] args) {
        double number = 10;
        try {
            double sqrt = squareRoot(number);
            if(sqrt>0) {
                System.out.printf("Square root of %.2f is approximately %.6f\n", number, sqrt);
            }
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }

    public static double squareRoot(double x) {

        if (x < 0) {
            throw new ArithmeticException("Cannot compute square root of negative number");
        }  // Negative number, return error or handle accordingly
        if (x == 0 || x == 1) return x;

        double low = 0;
        double high = x;
        double mid = 0;

        // Precision level
        double epsilon = 1e-6;

        while ((high - low) > epsilon) {
            mid = (low + high) / 2;

            if (mid * mid > x) {
                high = mid;
            } else {
                low = mid;
            }
        }

        return (low + high) / 2;
    }
}

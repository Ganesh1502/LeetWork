public class ModularExponentiation {
    public static void main(String[] args) {
        int a = 2, b = 10, c = 1000000007;  // Example values
        System.out.println(modularExponentiation(a, b, c));  // Output: 1024
    }

    public static long modularExponentiation(int a, int b, int c) {
        long result = 1;
        long base = a % c; // Handle large numbers by taking mod early

        while (b > 0) {
            // If b is odd, multiply result with base
            if ((b & 1) == 1) {
                result = (result * base) % c;
            }

            // Square the base and reduce exponent by half
            base = (base * base) % c;
            b >>= 1;  // Equivalent to b = b / 2
        }
        return result;
    }
}

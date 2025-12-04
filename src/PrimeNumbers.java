public class PrimeNumbers {
    public static void main(String[] args) {
        System.out.println("Prime numbers up to 40:");

        for (int number = 2; number <= 40; number++) {
            if (isPrime(number)) {
                System.out.print(number + " ");
            }
        }
    }

    // Method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false;

        // Check for factors from 2 to √n
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

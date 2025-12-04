import java.util.Set;
import java.util.TreeSet;

public class FactorsNumber {

    public static void main(String[] args) {
        System.out.println(factors(20));
    }

    public static Set factors(int n) {
        Set<Integer> fact = new TreeSet<Integer>();
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                fact.add(i);
                fact.add(n / i);
            }
        }
        return fact;
    }
}

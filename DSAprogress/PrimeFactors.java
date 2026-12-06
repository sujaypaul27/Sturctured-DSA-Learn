import java.util.ArrayList;
import java.util.List;

public class PrimeFactors {
    public List<Integer> getPrimeFactors(int n) {
        List<Integer> factors = new ArrayList<>();
        for (int d = 2; d * d <= n; d++) {
            while (n % d == 0) {
                factors.add(d);
                n /= d;
            }
        }
        if (n > 1) {
            factors.add(n);
        }
        return factors;
    }
}

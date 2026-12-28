public class PowXN {
    public double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1 / x;
            exp = -exp;
        }
        double result = 1.0;
        double current = x;
        while (exp > 0) {
            if ((exp % 2) == 1) {
                result *= current;
            }
            current *= current;
            exp /= 2;
        }
        return result;
    }
}

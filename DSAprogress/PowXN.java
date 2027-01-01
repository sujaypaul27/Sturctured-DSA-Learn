public class PowXN {
    public double myPow(double x, int n) {
        long power = n;
        if (power < 0) {
            x = 1.0 / x;
            power = -power;
        }
        double result = 1.0;
        double current = x;
        while (power > 0) {
            if ((power & 1) == 1) {
                result *= current;
            }
            current *= current;
            power >>= 1;
        }
        return result;
    }
}

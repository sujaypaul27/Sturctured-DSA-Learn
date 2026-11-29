public class PowerOfNumber {
    public double myPow(double x, int n) {
        long exponent = n;
        if (exponent < 0) {
            x = 1 / x;
            exponent = -exponent;
        }

        double result = 1.0;
        double currentProduct = x;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result *= currentProduct;
            }
            currentProduct *= currentProduct;
            exponent >>= 1;
        }
        return result;
    }
}

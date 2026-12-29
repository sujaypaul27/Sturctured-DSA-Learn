package sujay.math;

public class IntegerSquareRoot {
    public int mySqrt(int x) {
        if (x < 2) {
            return x;
        }
        long left = 1;
        long right = x / 2;
        int ans = 0;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long square = mid * mid;
            if (square == x) {
                return (int) mid;
            } else if (square < x) {
                ans = (int) mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }
}

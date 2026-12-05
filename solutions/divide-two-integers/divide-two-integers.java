class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        boolean isNegative = (dividend < 0) ^ (divisor < 0);

        long dvd = -Math.abs((long) dividend);
        long dvs = -Math.abs((long) divisor);
        long quotient = 0;

        while (dvd <= dvs) {
            long temp = dvs;
            long multiple = 1;

            // Both dvd and dvs are negative, so we shift while (temp << 1) >= dvd
            while ((temp << 1) >= dvd) {
                temp <<= 1;
                multiple <<= 1;
            }

            dvd -= temp;
            quotient += multiple;
        }

        return isNegative ? (int) -quotient : (int) quotient;
    }
}
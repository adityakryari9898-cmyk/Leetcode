class Solution {
    public double myPow(double x, int n) {
        long e = Math.abs((long) n); // pehle long mein cast, taaki overflow na ho

        double result = 1.0;
        while (e > 0) {
            if ((e & 1) == 1) {
                result *= x;
            }
            x *= x;
            e >>= 1;
        }

        return n < 0 ? 1 / result : result;
    }
}
import java.util.Arrays;

class Solution {
    public long putMarbles(int[] weights, int k) {
        int n = weights.length;
        if (k == 1 || k == n) {
            return 0L;
        }

        long[] pairs = new long[n - 1];
        for (int i = 0; i < n - 1; i++) {
            pairs[i] = (long) weights[i] + weights[i + 1];
        }

        Arrays.sort(pairs);

        long diff = 0L;
        for (int i = 0; i < k - 1; i++) {
            diff += pairs[n - 2 - i] - pairs[i];
        }

        return diff;
    }
}
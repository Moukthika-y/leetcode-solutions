import java.util.Arrays;

class Solution {
    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        int maxH = maxConsecutive(hBars);
        int maxV = maxConsecutive(vBars);
        int side = Math.min(maxH + 1, maxV + 1);
        return side * side;
    }

    private int maxConsecutive(int[] bars) {
        if (bars == null || bars.length == 0) {
            return 0;
        }
        Arrays.sort(bars);
        int current = 1;
        int best = 1;
        for (int i = 1; i < bars.length; i++) {
            if (bars[i] == bars[i - 1] + 1) {
                current++;
                best = Math.max(best, current);
            } else {
                current = 1;
            }
        }
        return best;
    }
}
import java.util.Deque;
import java.util.LinkedList;

class Solution {
    public int[] maxSlidingWindow(int[] a, int k) {
        Deque<Integer> dq = new LinkedList<>();
        int n = a.length, l = 0, j = 0;
        int[] res = new int[n - k + 1];

        for (int r = 0; r < n; r++) {
            // Remove indices whose elements are smaller than current element
            while (!dq.isEmpty() && a[dq.peekLast()] < a[r]) {
                dq.pollLast();
            }

            dq.offerLast(r);

            // Remove index at front if it is outside the current window [l, r]
            if (dq.peekFirst() < l) {
                dq.pollFirst();
            }

            // Record maximum once window reaches size k
            if (r - l + 1 == k) {
                res[j++] = a[dq.peekFirst()];
                l++;
            }
        }

        return res;
    }
}
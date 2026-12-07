import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean canPartition(int[] arr, int k, int m) {
        int n = arr.length;
        if (n < k) {
            return false;
        }

        // pref[i] stores the number of valid dp states in dp[0 ... i - 1]
        int[] pref = new int[n + 2];
        pref[0] = 0;
        pref[1] = 1; // dp[0] = true

        Deque<Integer> maxDeque = new ArrayDeque<>();
        Deque<Integer> minDeque = new ArrayDeque<>();

        int left = 0;
        boolean canReachEnd = false;

        for (int i = 1; i <= n; i++) {
            int idx = i - 1;

            // Maintain decreasing deque for maximums
            while (!maxDeque.isEmpty() && arr[maxDeque.peekLast()] <= arr[idx]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(idx);

            // Maintain increasing deque for minimums
            while (!minDeque.isEmpty() && arr[minDeque.peekLast()] >= arr[idx]) {
                minDeque.pollLast();
            }
            minDeque.offerLast(idx);

            // Shrink window from the left until max - min <= m
            while (!maxDeque.isEmpty() && !minDeque.isEmpty()
                    && arr[maxDeque.peekFirst()] - arr[minDeque.peekFirst()] > m) {
                left++;
                if (maxDeque.peekFirst() < left) {
                    maxDeque.pollFirst();
                }
                if (minDeque.peekFirst() < left) {
                    minDeque.pollFirst();
                }
            }

            // Valid start index j must lie in [left, i - k]
            int rightBound = i - k;
            boolean currentDp = false;
            if (left <= rightBound) {
                int validStarts = pref[rightBound + 1] - pref[left];
                if (validStarts > 0) {
                    currentDp = true;
                }
            }

            pref[i + 1] = pref[i] + (currentDp ? 1 : 0);
            if (i == n) {
                canReachEnd = currentDp;
            }
        }

        return canReachEnd;
    }
}
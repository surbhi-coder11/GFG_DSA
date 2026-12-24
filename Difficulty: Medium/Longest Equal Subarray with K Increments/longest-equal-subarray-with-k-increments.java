import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int left = 0;
        long windowSum = 0;
        int maxLen = 0;
        Deque<Integer> dq = new ArrayDeque<>(); // stores indices, arr values decreasing

        for (int right = 0; right < n; right++) {
            windowSum += arr[right];

            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right]) {
                dq.pollLast();
            }
            dq.offerLast(right);

            while ((long) arr[dq.peekFirst()] * (right - left + 1) - windowSum > k) {
                windowSum -= arr[left];
                if (dq.peekFirst() == left) {
                    dq.pollFirst();
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
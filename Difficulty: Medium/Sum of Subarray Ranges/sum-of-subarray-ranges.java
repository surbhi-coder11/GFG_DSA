import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long sumMax = 0;
        long sumMin = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Sum of subarray minimums using monotonic increasing stack
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : arr[i];
            while (!stack.isEmpty() && arr[stack.peek()] > curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMin += (long) arr[mid] * count;
            }
            stack.push(i);
        }

        stack.clear();

        // 2. Sum of subarray maximums using monotonic decreasing stack
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : arr[i];
            while (!stack.isEmpty() && arr[stack.peek()] < curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMax += (long) arr[mid] * count;
            }
            stack.push(i);
        }

        return (int) (sumMax - sumMin);
    }
}
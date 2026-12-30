import java.util.Arrays;

class Solution {
    public int minTime(int[] times) {
        int n = times.length;
        if (n == 1) return times[0];
        if (n == 2) return Math.max(times[0], times[1]);

        Arrays.sort(times);
        int total = 0;
        int i = n - 1;

        while (i >= 3) {
            int strategy1 = 2 * times[0] + times[i] + times[i - 1];
            int strategy2 = times[1] + times[0] + times[i] + times[1];
            total += Math.min(strategy1, strategy2);
            i -= 2;
        }

        if (i == 2) {
            total += times[2] + times[0] + times[1];
        } else if (i == 1) {
            total += times[1];
        } else {
            total += times[0];
        }

        return total;
    }
}
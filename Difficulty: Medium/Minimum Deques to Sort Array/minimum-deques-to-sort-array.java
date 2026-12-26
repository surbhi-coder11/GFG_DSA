import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i; // original index
        }

        // Sort by value
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[0]));

        int deques = 1;
        boolean decreasing = true; // currently on the decreasing slope of the valley

        for (int i = 1; i < n; i++) {
            int prevPos = pairs[i - 1][1];
            int currPos = pairs[i][1];

            if (decreasing) {
                if (currPos > prevPos) {
                    // Switched from decreasing to increasing (hit the bottom of the valley)
                    decreasing = false;
                }
            } else {
                if (currPos < prevPos) {
                    // Cannot continue increasing slope; start a new deque
                    deques++;
                    decreasing = true;
                }
            }
        }

        return deques;
    }
}
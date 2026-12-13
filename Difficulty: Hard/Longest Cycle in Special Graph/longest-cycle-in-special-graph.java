import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] globallyVisited = new boolean[n];
        int maxCycleLength = -1;

        for (int i = 0; i < n; i++) {
            if (globallyVisited[i]) {
                continue;
            }

            Map<Integer, Integer> stepMap = new HashMap<>();
            int curr = i;
            int step = 0;

            while (curr != -1) {
                if (stepMap.containsKey(curr)) {
                    int cycleLength = step - stepMap.get(curr);
                    maxCycleLength = Math.max(maxCycleLength, cycleLength);
                    break;
                }

                if (globallyVisited[curr]) {
                    break;
                }

                stepMap.put(curr, step++);
                globallyVisited[curr] = true;

                if (adj.get(curr) != null && !adj.get(curr).isEmpty()) {
                    curr = adj.get(curr).get(0);
                } else {
                    curr = -1;
                }
            }
        }

        return maxCycleLength;
    }
}
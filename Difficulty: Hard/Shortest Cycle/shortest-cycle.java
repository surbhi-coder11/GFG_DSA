import java.util.*;

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int start = 0; start < V; start++) {
            int[] dist = new int[V];
            int[] parent = new int[V];
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> queue = new LinkedList<>();
            dist[start] = 0;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int curr = queue.poll();

                // Early pruning: no cycle through 'start' can beat 'ans'
                if (2 * dist[curr] + 1 >= ans) {
                    continue;
                }

                for (int nxt : adj.get(curr)) {
                    if (dist[nxt] == -1) {
                        dist[nxt] = dist[curr] + 1;
                        parent[nxt] = curr;
                        queue.offer(nxt);
                    } else if (parent[curr] != nxt) {
                        // Found a cycle connecting 'curr' and 'nxt'
                        int cycleLen = dist[curr] + dist[nxt] + 1;
                        if (cycleLen < ans) {
                            ans = cycleLen;
                        }
                    }
                }
            }

            // Shortest possible cycle in a simple graph has length 3
            if (ans == 3) {
                return 3;
            }
        }

        return (ans == Integer.MAX_VALUE) ? -1 : ans;
    }
}
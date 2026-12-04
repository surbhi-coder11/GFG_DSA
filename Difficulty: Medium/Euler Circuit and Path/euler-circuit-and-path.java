import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        // Step 1: Find a starting vertex that has at least one edge
        int startNode = -1;
        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty()) {
                startNode = i;
                break;
            }
        }

        // If there are no edges at all, an empty circuit trivially exists
        if (startNode == -1) {
            return 2;
        }

        // Step 2: Check connectivity of all non-isolated vertices using BFS
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(startNode);
        visited[startNode] = true;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.offer(v);
                }
            }
        }

        // If any vertex with edges wasn't reached, the graph is disconnected
        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return 0;
            }
        }

        // Step 3: Count vertices with an odd degree
        int oddDegreeCount = 0;
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0) {
                oddDegreeCount++;
            }
        }

        if (oddDegreeCount == 0) {
            return 2; // Eulerian Circuit
        } else if (oddDegreeCount == 2) {
            return 1; // Eulerian Path
        } else {
            return 0; // Neither
        }
    }
}
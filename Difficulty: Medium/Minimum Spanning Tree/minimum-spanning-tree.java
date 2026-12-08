import java.util.*;

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];

        // Min-heap storing int[]{weight, vertex} ordered by smallest edge weight
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, 0});

        int mstWeight = 0;
        int visitedCount = 0;

        while (!pq.isEmpty() && visitedCount < v) {
            int[] curr = pq.poll();
            int weight = curr[0];
            int u = curr[1];

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            mstWeight += weight;
            visitedCount++;

            for (ArrayList<Integer> edge : adj.get(u)) {
                int neighbor = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[neighbor]) {
                    pq.offer(new int[]{edgeWeight, neighbor});
                }
            }
        }

        return mstWeight;
    }
}
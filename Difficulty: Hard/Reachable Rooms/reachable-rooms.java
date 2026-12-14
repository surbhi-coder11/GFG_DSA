import java.util.*;

class Solution {
    private int timer = 0;

    int reachableRooms(int n, int gates[][]) {
        List<List<Integer>> adj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] gate : gates) {
            adj.get(gate[0]).add(gate[1]);
        }

        // Tarjan's algorithm to find Strongly Connected Components (SCCs)
        int[] disc = new int[n + 1];
        int[] low = new int[n + 1];
        int[] sccId = new int[n + 1];
        boolean[] onStack = new boolean[n + 1];
        Deque<Integer> stack = new ArrayDeque<>();

        int sccCount = 0;
        for (int i = 1; i <= n; i++) {
            if (disc[i] == 0) {
                sccCount = tarjan(i, adj, disc, low, sccId, onStack, stack, sccCount);
            }
        }

        // Count size of each SCC and out-degree of each SCC in the condensation DAG
        int[] sccSize = new int[sccCount];
        int[] sccOutDegree = new int[sccCount];

        for (int u = 1; u <= n; u++) {
            int compU = sccId[u];
            sccSize[compU]++;
            for (int v : adj.get(u)) {
                int compV = sccId[v];
                if (compU != compV) {
                    sccOutDegree[compU]++;
                }
            }
        }

        int zeroOutDegreeComponents = 0;
        int answer = 0;
        for (int c = 0; c < sccCount; c++) {
            if (sccOutDegree[c] == 0) {
                zeroOutDegreeComponents++;
                answer = sccSize[c];
            }
        }

        return zeroOutDegreeComponents == 1 ? answer : 0;
    }

    private int tarjan(
        int u,
        List<List<Integer>> adj,
        int[] disc,
        int[] low,
        int[] sccId,
        boolean[] onStack,
        Deque<Integer> stack,
        int sccCount
    ) {
        disc[u] = low[u] = ++timer;
        stack.push(u);
        onStack[u] = true;

        for (int v : adj.get(u)) {
            if (disc[v] == 0) {
                sccCount = tarjan(v, adj, disc, low, sccId, onStack, stack, sccCount);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            while (true) {
                int node = stack.pop();
                onStack[node] = false;
                sccId[node] = sccCount;
                if (node == u) {
                    break;
                }
            }
            sccCount++;
        }

        return sccCount;
    }
}
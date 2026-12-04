import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public ArrayList<Integer> findOrder(int n, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        int[] inDegree = new int[n];
        for (int[] pair : pre) {
            int task = pair[0];
            int prereq = pair[1];
            adj.get(prereq).add(task);
            inDegree[task]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        ArrayList<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int nextTask : adj.get(curr)) {
                inDegree[nextTask]--;
                if (inDegree[nextTask] == 0) {
                    queue.offer(nextTask);
                }
            }
        }

        // Return empty list if a cycle prevented completing all tasks
        if (order.size() != n) {
            return new ArrayList<>();
        }

        return order;
    }
}
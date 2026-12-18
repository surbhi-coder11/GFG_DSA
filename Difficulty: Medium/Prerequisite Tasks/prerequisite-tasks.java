import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public boolean prerequisiteTasks(int n, int[][] pre) {
        // Step 1: Build adjacency list and compute in-degrees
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

        // Step 2: Enqueue all tasks that have no prerequisites (in-degree == 0)
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Step 3: Process tasks in topological order
        int completedTasks = 0;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            completedTasks++;

            for (int nextTask : adj.get(curr)) {
                inDegree[nextTask]--;
                if (inDegree[nextTask] == 0) {
                    queue.offer(nextTask);
                }
            }
        }

        // If all n tasks were completed, there is no cycle
        return completedTasks == n;
    }
}
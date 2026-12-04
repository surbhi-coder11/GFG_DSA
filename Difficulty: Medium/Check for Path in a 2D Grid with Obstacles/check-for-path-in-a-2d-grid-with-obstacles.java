import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public boolean isPathPossible(int[][] mat) {
        int n = mat.length;
        boolean[][] visited = new boolean[n][n];
        Queue<int[]> queue = new LinkedList<>();

        // Step 1: Find the starting cell (value 1)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1) {
                    queue.offer(new int[]{i, j});
                    visited[i][j] = true;
                    break;
                }
            }
            if (!queue.isEmpty()) break;
        }

        // 4-directional movement (up, right, down, left)
        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, 1, 0, -1};

        // Step 2: BFS traversal through valid cells (3) to reach destination (2)
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            for (int i = 0; i < 4; i++) {
                int nr = r + dRow[i];
                int nc = c + dCol[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc]) {
                    if (mat[nr][nc] == 2) {
                        return true;
                    }
                    if (mat[nr][nc] == 3) {
                        visited[nr][nc] = true;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
        }

        return false;
    }
}
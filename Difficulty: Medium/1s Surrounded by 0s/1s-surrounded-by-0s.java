import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int cntOnes(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];
        Queue<int[]> queue = new LinkedList<>();

        // Step 1: Enqueue all '1's on the first and last rows
        for (int j = 0; j < m; j++) {
            if (grid[0][j] == 1 && !visited[0][j]) {
                visited[0][j] = true;
                queue.offer(new int[]{0, j});
            }
            if (grid[n - 1][j] == 1 && !visited[n - 1][j]) {
                visited[n - 1][j] = true;
                queue.offer(new int[]{n - 1, j});
            }
        }

        // Enqueue all '1's on the first and last columns
        for (int i = 0; i < n; i++) {
            if (grid[i][0] == 1 && !visited[i][0]) {
                visited[i][0] = true;
                queue.offer(new int[]{i, 0});
            }
            if (grid[i][m - 1] == 1 && !visited[i][m - 1]) {
                visited[i][m - 1] = true;
                queue.offer(new int[]{i, m - 1});
            }
        }

        // 4-directional movement (up, right, down, left)
        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, 1, 0, -1};

        // Step 2: Mark all '1's connected to the boundary as visited (escapable)
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            for (int i = 0; i < 4; i++) {
                int nr = r + dRow[i];
                int nc = c + dCol[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m
                        && grid[nr][nc] == 1 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        // Step 3: Count '1's that were never reached from the boundary
        int trappedOnes = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    trappedOnes++;
                }
            }
        }

        return trappedOnes;
    }
}
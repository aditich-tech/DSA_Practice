//MSBFS
class Pair {
    int r, c;

    Pair(int r, int c) {
        this.r = r;
        this.c = c;
    }
}

class Solution {

    int[] dr = {-1, 0, 1, 0};
    int[] dc = {0, 1, 0, -1};

    boolean isValid(int r, int c, int n, int m) {
        return r >= 0 && r < n && c >= 0 && c < m;
    }

    int bfs(int[][] grid, boolean[][] visited, Queue<Pair> q) {

        int n = grid.length;
        int m = grid[0].length;

        int dist = -1;

        while (!q.isEmpty()) {

            int size = q.size();
            dist++;

            for (int i = 0; i < size; i++) {

                Pair p = q.poll();

                int r = p.r;
                int c = p.c;

                for (int k = 0; k < 4; k++) {

                    int nr = r + dr[k];
                    int nc = c + dc[k];

                    if (isValid(nr, nc, n, m) && !visited[nr][nc]) {

                        visited[nr][nc] = true;
                        q.add(new Pair(nr, nc));
                    }
                }
            }
        }
        return dist;
    }

    public int maxDistance(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];
        Queue<Pair> q = new LinkedList<>();

        // Add all land cells initially
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) {

                    q.add(new Pair(i, j));
                    visited[i][j] = true;
                }
            }
        }

        // All water or all land
        if (q.isEmpty() || q.size() == n * m) {
            return -1;
        }
        return bfs(grid, visited, q);
    }
}

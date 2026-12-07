//msbfs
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

    void bfs(int[][] heights, boolean[][] visited, Queue<Pair> q) {

        int n = heights.length;
        int m = heights[0].length;

        while (!q.isEmpty()) {

            Pair p = q.poll();
            int r = p.r;
            int c = p.c;

            for (int k = 0; k < 4; k++) {

                int nr = r + dr[k];
                int nc = c + dc[k];

                if (isValid(nr, nc, n, m) &&
                    !visited[nr][nc] &&
                    heights[nr][nc] >= heights[r][c]) {

                    visited[nr][nc] = true;
                    q.add(new Pair(nr, nc));
                }
            }
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int n = heights.length;
        int m = heights[0].length;

        boolean[][] a = new boolean[n][m];
        boolean[][] b = new boolean[n][m];

        Queue<Pair> q1 = new LinkedList<>();
        Queue<Pair> q2 = new LinkedList<>();

        // Pacific boundary
        for (int i = 0; i < n; i++) {
            a[i][0] = true;
            q1.add(new Pair(i, 0));
        }

        for (int j = 1; j < m; j++) {
            a[0][j] = true;
            q1.add(new Pair(0, j));
        }

        // Atlantic boundary
        for (int i = 0; i < n; i++) {
            b[i][m - 1] = true;
            q2.add(new Pair(i, m - 1));
        }

        for (int j = 0; j < m - 1; j++) {
            b[n - 1][j] = true;
            q2.add(new Pair(n - 1, j));
        }

        // Multiple Source BFS
        bfs(heights, a, q1);
        bfs(heights, b, q2);

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (a[i][j] && b[i][j]) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }
        return ans;
    }
}
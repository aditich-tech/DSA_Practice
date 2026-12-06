
class Solution {

    class Pair {
        int row, col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int orangesRotting(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] isVisited = new boolean[n][m];

        Queue<Pair> q = new LinkedList<>();

        int fresh = 0;

        // Add all rotten oranges to queue
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(grid[i][j] == 2) {
                    q.add(new Pair(i, j));
                    isVisited[i][j] = true;
                }
                else if(grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        return bfs(grid, q, isVisited, fresh);
    }

    public int bfs(int[][] grid, Queue<Pair> q,
                   boolean[][] isVisited, int fresh) {

        int n = grid.length;
        int m = grid[0].length;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int time = 0;

        while(!q.isEmpty() && fresh > 0) {

            int size = q.size();

            for(int i = 0; i < size; i++) {

                Pair curr = q.poll();

                for(int d = 0; d < 4; d++) {

                    int nr = curr.row + dr[d];
                    int nc = curr.col + dc[d];

                    if(nr >= 0 && nr < n &&
                       nc >= 0 && nc < m &&
                       grid[nr][nc] == 1 &&
                       !isVisited[nr][nc]) {

                        isVisited[nr][nc] = true;
                        grid[nr][nc] = 2;
                        fresh--;

                        q.add(new Pair(nr, nc));
                    }
                }
            }

            time++;
        }

        return fresh == 0 ? time : -1;
    }
}

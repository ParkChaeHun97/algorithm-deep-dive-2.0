package shortest_path.problem.BOJ_2206_벽_부수고_이동하기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

    static class Obj {
        int r;
        int c;
        int dist;
        int broken; // 0: 벽 안 부숨, 1: 벽 부숨

        Obj(int r, int c, int dist, int broken) {
            this.r = r;
            this.c = c;
            this.dist = dist;
            this.broken = broken;
        }
    }

    static final int[] dr = {-1, 1, 0, 0};
    static final int[] dc = {0, 0, -1, 1};

    static int n, m;
    static int[][] map;
    static boolean[][][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        map = new int[n][m];
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < m; j++) {
                map[i][j] = line.charAt(j) - '0';
            }
        }

        if (n == 1 && m == 1) {
            System.out.print(map[0][0] == 0 ? 1 : -1);
            return;
        }

        System.out.print(bfs());
    }

    static int bfs() {
        visited = new boolean[n][m][2];
        Queue<Obj> queue = new ArrayDeque<>();

        visited[0][0][0] = true;
        queue.add(new Obj(0, 0, 1, 0));

        while (!queue.isEmpty()) {
            Obj cur = queue.poll();
            if (cur.r == n - 1 && cur.c == m - 1) { // 도착 했을시
                return cur.dist;
            }

            for (int i = 0; i < 4; i++) {
                int nr = cur.r + dr[i];
                int nc = cur.c + dc[i];

                if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;

                if (map[nr][nc] == 0) { // 벽이 아님
                    if (!visited[nr][nc][cur.broken]) { // 벽을 부수지 않은 상태에서 방문하지 않았다면?
                        visited[nr][nc][cur.broken] = true; // 벽을 부수지 않은 상태로 방문 처리
                        queue.add(new Obj(nr, nc, cur.dist + 1, cur.broken));
                    }
                } else if (map[nr][nc] == 1 && cur.broken == 0) { // 다음이 벽이고 현재 부수지 않음
                    if (!visited[nr][nc][1]) { //
                        visited[nr][nc][1] = true; // 벽을 부순 상태로 방문처리
                        queue.add(new Obj(nr, nc, cur.dist + 1, 1));
                    }
                }
            }
        }

        return -1;
    }
}
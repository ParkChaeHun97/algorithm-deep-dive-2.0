package graph_search.problem.BOJ_14502_연구소;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    static int[][] map;
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    static int n, m, max = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        map = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        buildWall(0, 0);
        System.out.println(max);
    }

    // 빈 칸 중 3곳을 골라 벽을 세우는 백트래킹
    static void buildWall(int start, int wallCount) {
        if (wallCount == 3) {
            max = Math.max(max, simulateVirus());
            return;
        }

        int total = n * m;
        for (int idx = start; idx < total; idx++) {
            int r = idx / m;
            int c = idx % m;
            if (map[r][c] == 0) {
                map[r][c] = 1;
                buildWall(idx + 1, wallCount + 1);
                map[r][c] = 0;
            }
        }
    }

    // 깊은 복사 후 BFS로 바이러스 확산 및 안전 영역 계산
    static int simulateVirus() {
        int[][] copyMap = new int[n][m];
        Queue<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                copyMap[i][j] = map[i][j];
                if (copyMap[i][j] == 2) {
                    queue.add(new int[]{i, j});
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int cr = curr[0];
            int cc = curr[1];

            for (int d = 0; d < 4; d++) {
                int nr = cr + dr[d];
                int nc = cc + dc[d];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && copyMap[nr][nc] == 0) {
                    copyMap[nr][nc] = 2;
                    queue.add(new int[]{nr, nc});
                }
            }
        }

        int safeArea = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (copyMap[i][j] == 0) {
                    safeArea++;
                }
            }
        }
        return safeArea;
    }
}
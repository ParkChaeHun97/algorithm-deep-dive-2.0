package graph_search.problem.BOJ_7569_토마토;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

/**
 * 1. 저장될 때부터 모든 토마토가 익어있으면 0을 출력
 * 2. 익는 토마토는 상 하 좌 우 아래 위로 퍼진다.
 *
 * bfs
 * - 시작부터 모두 큐에 넣고 한번에 돌린다.
 * - 인덱스 체크, 0이면 방문 현재 값 + 1 저장
 *
 *
 * */

public class Main {
    // 상 하 좌 우 아래 위
    final static int[] dr = {-1, 1, 0, 0, 0, 0};
    final static int[] dc = {0, 0, -1, 1, 0, 0};
    final static int[] dh = {0, 0, 0, 0, -1, 1};

    static Queue<int[]> queue = new ArrayDeque<>();

    static boolean noZero = true; // 시작부터 zero가 없는경우를 생각
    static int m, n, h; // 열, 행, 높이
    static int[][][] map;
    static int maxDay = 0;

    public static void main(String[] args) throws IOException {
        input();

        if(noZero) {
            System.out.print(0);
            return;
        }

        bfs();

        System.out.print(check());


    }

    static int check() {
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < m; k++) {
                    if(map[i][j][k] == 0) {
                        return -1;
                    }
                    maxDay = Math.max(maxDay, map[i][j][k]);
                }
            }
        }
        return maxDay - 1;
    }

    static void bfs() {
        while (!queue.isEmpty()) {
            int[] poll = queue.poll();
            int cR = poll[0];
            int cC = poll[1];
            int cH = poll[2];

            for (int i = 0; i < 6; i++) {
                int nR = dr[i] + cR;
                int nC = dc[i] + cC;
                int nH = dh[i] + cH;

                // 열 m, 행 n, 높이 h
                if(nR >= 0 && nR < n && nC >= 0 && nC < m && nH >= 0 && nH < h) {
                    int nNumber = map[nH][nR][nC];
                    if(nNumber == 0) {
                        map[nH][nR][nC] = map[cH][cR][cC] + 1;
                        queue.add(new int[]{nR, nC, nH});
                    }

                }

            }

        }
    }

    static void input() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        m = Integer.parseInt(st.nextToken());
        n = Integer.parseInt(st.nextToken());
        h = Integer.parseInt(st.nextToken());

        map = new int[h][n][m];

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < n; j++) {
                st = new StringTokenizer(br.readLine());
                for (int k = 0; k < m; k++) {
                    int number = Integer.parseInt(st.nextToken());
                    if(number == 1) queue.add(new int[]{j, k, i});
                    if(number == 0) noZero = false;
                    map[i][j][k] = number;

                }
            }
        }


    }

}

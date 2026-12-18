package graph_search.problem.PGS_석유_시추;


import java.util.*;

class Solution {
    static int[] dR = {-1, 1, 0, 0};
    static int[] dC = {0, 0, -1, 1};

    public int solution(int[][] land) {
        int max = 0;
        boolean[][] visited = new boolean[land.length][land[0].length];

        int[] colOil = new int[land[0].length]; // 열마다 오일을 누적으로 쌓기.


        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[i].length; j++) {
                if (!visited[i][j] && land[i][j] == 1) { // 방문하지 않았거나 1이면 bfs수행
                    bfs(i, j, visited, land, colOil);
                }
            }

        }

        // 가장 많이 펄 수 있는 컬럼 찾기.
        for(int col : colOil) {
            max = Math.max(col, max);
        }

        return max;
    }

    static void bfs(int r, int c, boolean[][] visited, int[][] land, int[] colOil) {
        int count = 1;

        Queue<int[]> queue = new ArrayDeque<>();
        Set<Integer> cols = new HashSet<>(); // 포함되는 열을 찾기 (중복x)
        visited[r][c] = true;
        cols.add(c);
        queue.add(new int[]{r, c});

        while (!queue.isEmpty()) {
            int[] poll = queue.poll();
            int cR = poll[0];
            int cC = poll[1];

            for (int i = 0; i < 4; i++) {
                int nR = cR + dR[i];
                int nC = cC + dC[i];

                if (nR >= 0 && nR < land.length && nC >= 0 && nC < land[0].length) {
                    if (!visited[nR][nC] && land[nR][nC] == 1) {
                        visited[nR][nC] = true;
                        count++;
                        queue.add(new int[]{nR, nC});
                        cols.add(nC);
                    }
                }

            }

        }

        for(int col : cols) {
            colOil[col] += count; // 한 그룹의 오일양을, 포함되는 col마다 누적시킨다.
        }


    }
}

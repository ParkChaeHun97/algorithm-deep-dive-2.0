package brute_force_backtracking.problem.BOJ_1107_리모컨;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    static int minResult;
    static boolean[] numberButton = new boolean[10];
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());

        minResult = Math.abs(n - 100);

        Arrays.fill(numberButton, true);
        if (m > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            while (st.hasMoreTokens()) {
                numberButton[Integer.parseInt(st.nextToken())] = false;
            }
        }

        // 2. 1자리 ~ 6자리까지 모든 가능한 채널 조합 탐색
        dfs(0, 0);

        System.out.print(minResult);
    }

    static void dfs(int depth, int currentChannel) {
        if (depth > 0) {
            // 누른 숫자 자릿수(depth) + 목표 채널까지의 +, - 횟수
            int pressCount = depth + Math.abs(n - currentChannel);
            minResult = Math.min(minResult, pressCount);
        }

        // N의 최댓값이 500,000이므로 최대 6자리(999,999)까지만 확인하면 충분
        if (depth == 6) {
            return;
        }

        for (int i = 0; i < 10; i++) {
            if (!numberButton[i]) continue;
            dfs(depth + 1, currentChannel * 10 + i);
        }
    }
}
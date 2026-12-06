package brute_force_backtracking.problem.BOJ_15651_N과_M_3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// for문은 1, n까지
// depth가 m이면 출력

public class Main {
    static int n, m;
    static int[] numbers;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        input();
        backtracking(0);
        System.out.print(sb.toString());

    }

    static void input() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        numbers = new int[m];
    }


    static void backtracking(int depth) {
        if(depth == m) {
            for(int n : numbers) {
                sb.append(n + " ");
            }
            sb.append("\n");
            return;
        }

        for(int i = 1; i <= n; i++) {
            numbers[depth] = i;
            backtracking(depth + 1);
        }

    }
}

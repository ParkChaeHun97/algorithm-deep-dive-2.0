package brute_force_backtracking.problem.BOJ_15655_N과_M_6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    static int n, m;
    static int[] numbers, outputs;
    static boolean[] used;
    static StringBuilder sb = new StringBuilder();


    public static void main(String[] args) throws IOException {
        input();
        dfs(0, 0);
        System.out.print(sb);
    }

    static void input() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        numbers = new int[n];
        used = new boolean[n];
        outputs = new int[m];


        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(numbers);

    }

    static void dfs(int depth, int start) {
        if(depth == m) {
            for (int var : outputs) {
                sb.append(var).append(" ");
            }
            sb.append("\n");
            return;
        }

        for (int i = start; i < n; i++) {
            if(used[i]) continue;
            used[i] = true;
            outputs[depth] = numbers[i];
            dfs(depth + 1, i);
            used[i] = false;
        }
    }

}

package implementation.problem.BOJ_2439_별_찍기_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * n이  5라면
 * 4 1
 * 3 2
 * 2 3
 * 1 4
 * 0 5
 *
 *
 * */

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());

        for (int i = 1; i <= n; i++) {
            // n - i 만큼 공백 찍기
            for (int j = 0; j < n - i; j++) {
                sb.append(" ");
            }
            // i 만큼 별 찍기
            for (int j = 0; j < i; j++) {
                sb.append("*");
            }
            sb.append("\n");
        }

        System.out.print(sb);

    }
}

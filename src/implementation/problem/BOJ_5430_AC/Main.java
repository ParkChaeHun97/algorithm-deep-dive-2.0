package implementation.problem.BOJ_5430_AC;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    static String command, str; // 명령어
    static Deque<Integer> deque; // 배열 대신 덱 사용
    static String[] strArr;
    static int n; // 원소 갯수
    static int tc; // tc

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        tc = Integer.parseInt(br.readLine());
        run();
        System.out.print(sb);
    }

    static void run() throws IOException {
        for (int i = 0; i < tc; i++) {
            input();
            makeDeque(n);

            boolean isReversed = false; // 현재 뒤집힌 상태인지 기록
            boolean isError = false;

            for (int j = 0; j < command.length(); j++) {
                if (command.charAt(j) == 'R') {
                    isReversed = !isReversed; // 실제로 뒤집지 않고 상태만 반전
                } else {
                    if (deque.isEmpty()) { // 덱이 비어있을 때 D가 나오면 에러
                        sb.append("error").append("\n");
                        isError = true;
                        break;
                    }
                    drop(isReversed);
                }
            }

            if (isError) continue;
            makeOutput(isReversed);
        }
    }

    static void input() throws IOException {
        command = br.readLine();
        n = Integer.parseInt(br.readLine());
        str = br.readLine();
        if (n > 0) {
            strArr = str.substring(1, str.length() - 1).split(",");
        }
    }

    static void makeDeque(int n) {
        deque = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            deque.addLast(Integer.parseInt(strArr[i]));
        }
    }

    static void drop(boolean isReversed) {
        if (isReversed) {
            deque.pollLast(); // 뒤집힌 상태면 뒤에서 제거
        } else {
            deque.pollFirst(); // 정방향이면 앞에서 제거
        }
    }

    static void makeOutput(boolean isReversed) {
        sb.append("[");
        while (!deque.isEmpty()) {
            // 방향에 맞춰 앞에서부터 또는 뒤에서부터 꺼내며 출력 조립
            sb.append(isReversed ? deque.pollLast() : deque.pollFirst());
            if (!deque.isEmpty()) {
                sb.append(",");
            }
        }
        sb.append("]\n");
    }
}
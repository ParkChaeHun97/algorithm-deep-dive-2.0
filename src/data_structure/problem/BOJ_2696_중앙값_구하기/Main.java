package data_structure.problem.BOJ_2696_중앙값_구하기;

// pq 두개 사용 최소힙 최대힙

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    static int tc;
    static int num;
    static int count;

    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        run();
    }
    static void run() throws IOException {
        solveTestCases();
        System.out.print(sb.toString());
    }

    static void solveTestCases() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 1. tc 입력 받기
        tc = Integer.parseInt(br.readLine());


        for(int i = 0; i < tc; i++) {
            // 2. 원소 갯수 입력받기
            num = Integer.parseInt(br.readLine());
            sb.append((num / 2) + 1).append("\n");

            StringBuilder intSb = new StringBuilder();

            for (int j = 0; j < (int) Math.ceil((double) num / 10); j++) {
                intSb.append(br.readLine()).append(" ");
            }

            StringTokenizer st = new StringTokenizer(intSb.toString());

            PriorityQueue<Integer> minPq = new PriorityQueue<>();
            PriorityQueue<Integer> maxPq = new PriorityQueue<>( (a, b) -> Integer.compare(b, a));

            // 3. 원소 하나 입력 받고(sb저장) 최소힙에 넣기
            minPq.add(Integer.parseInt(st.nextToken()));
            count = 0; // 카운트 초기화
            sb.append(minPq.peek()).append(" ");
            count++;

            findMedians(st, minPq, maxPq);

            sb.append("\n");


        }




    }

    static void findMedians(StringTokenizer st, PriorityQueue<Integer> minPq, PriorityQueue<Integer> maxPq) {
        // 토큰에 원소가 없을 때 까지 반복
        while (st.hasMoreTokens()) {
            if(count % 10 == 0) sb.append("\n");

            int number1 = Integer.parseInt(st.nextToken());
            int number2 = Integer.parseInt(st.nextToken());

            // 작은수는 최대힙, 큰수는 최소힙에 넣는다.
            // 두 힙을 일렬로 세우면 사이에 있는 값이 중간값
            if(number1 >= number2) {
                minPq.add(number1);
                maxPq.add(number2);
            } else {
                minPq.add(number2);
                maxPq.add(number1);
            }

            // 최소힙의 peek보다 max힙의 peek가 더크면 서로 교체해서 sb에 삽입한다.
            if(minPq.peek() < maxPq.peek()) {
                minPq.add(maxPq.poll());
                maxPq.add(minPq.poll());
            }

            // 항상 수가 더 많은 최소힙을 삽입한다.
            sb.append(minPq.peek()).append(" ");
            count++;

        }
    }


}

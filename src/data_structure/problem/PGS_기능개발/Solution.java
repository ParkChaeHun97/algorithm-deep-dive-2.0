package data_structure.problem.PGS_기능개발;

import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        Queue<Integer> task = new ArrayDeque<>();

        // 처리에 필요한 시간을 순서대로 넣기
        for (int i = 0; i < progresses.length; i++) {
            int needDay = (100 - progresses[i]) % speeds[i] == 0 ?
                    (100 - progresses[i]) / speeds[i] : (100 - progresses[i]) / speeds[i] + 1;
            task.add(needDay);
        }

        List<Integer> list = new ArrayList<>();

        while(!task.isEmpty()) {
            int needDays = task.poll();
            int clear = 1; // 완료된 일

            while(!task.isEmpty()) {
                if(needDays >= task.peek()) { // 제일 앞의 일이 필요한 날보다 적음
                    task.poll();
                    clear++;
                } else break;
            }

            list.add(clear);

        }

        int[] result = list.stream().mapToInt(Integer::intValue).toArray();


        return result;
    }
}

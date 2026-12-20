package data_structure.problem.PGS_롤케이크_자르기;

import java.util.*;

class Solution {
    public int solution(int[] topping) {
        Map<Integer, Integer> a = new HashMap<>();
        Map<Integer, Integer> b = new HashMap<>();

        int answer = 0;

        for (int i = 0; i < topping.length; i++) {
            a.put(topping[i], a.getOrDefault(topping[i], 0) + 1);
        }

        // 토핑을 b로 나눠주기
        for (int i = 0; i < topping.length; i++) {
            b.put(topping[i], a.getOrDefault(topping[i], 0) + 1);
            // a에게서 토핑 빼기

            a.put(topping[i], a.getOrDefault(topping[i], 0) - 1);
            // 토핑이 0이 됐으면 없애기
            if (a.get(topping[i]) == 0) {
                a.remove(topping[i]);
            }

            if (a.size() == b.size()) answer++;
        }


        return answer;
    }
}

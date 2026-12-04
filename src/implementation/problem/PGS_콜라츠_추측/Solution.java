package implementation.problem.PGS_콜라츠_추측;

class Solution {
    public int solution(int num) {
        if(num == 1) return 0;

        int answer = 0;

        while(true) {
            answer++;
            if(answer > 500) return -1;

            if (num % 2 == 0) num /= 2;
            else if (num % 2 == 1)  num = num * 3 + 1;

            if(num == 1) break;
        }

        return answer;
    }
}
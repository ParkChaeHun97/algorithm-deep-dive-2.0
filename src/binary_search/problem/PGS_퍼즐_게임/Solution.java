package binary_search.problem.PGS_퍼즐_게임;

/**
 현재 퍼즐의 난이도를 diff

 현재 퍼즐의 소요 시간을 time_cur

 이전 퍼즐의 소요 시간을 time_prev

 숙련도를 level

 1. diff <= level -> time_cur만큼 시간 사용 해결
 2. diff > level 이면 diff - level 번 틀린다.
 - time_cur 만큼 시간을 사용하며
 - time_prev 만큼 시간을 사용해 이전 퍼즐을 다시 푼다.
 - 이전 퍼즐을 다시 풀때는 틀리지 않는다.

 diff = 3
 time_cur = 2
 time_prev = 4

 level = 1이면 3 - 1 = 2번 틀린다.
 2번 틀리면 cur + prev = 6
 6 * 2번 틀린거 + 현재 깨야하는 2 = 14 시간 사용



 */

class Solution {

    public static void main(String[] args) {
        Solution s = new Solution();
        s.solution(new int[]{1, 5, 3}, new int[]{2, 4, 7}, 30);
    }

    public int solution(int[] diffs, int[] times, long limit) {

        // 레벨은 limit과 관계를 가지므로
        // limit만큼 이분탐색 하기
        long result = 0;
        long low = 1;
        long high = limit;
        long level = (low +  high) / 2;


        while (low <= high) {
            long totalTimes = getTotalTimes(diffs, times, level);

            // 실패하면 low를 level로 바꾼후 level을 다시 갱신한다.
            // 성공하면 high를 level로 바꾼 후 level을 다시 갱신한다.
            if (limit >= totalTimes) {
                high = level - 1;
                result = level; // 기록하고 최대한 맞출 수 있는지 더 탐색한다.
            }
            else low = level + 1;

            level = (low + high) / 2;


        }
        return (int) result;
    }

    private static long getTotalTimes(int[] diffs, int[] times, long level) {
        long totalTimes = 0;

        for (int i = 0; i < diffs.length; i++) {
            int diff = diffs[i];
            int time_cur = times[i];
            int time_prev = i == 0 ? 0 : times[i - 1];

            if (diff <= level) totalTimes += time_cur;
            else {
                int wrong = diff - (int) level;
                totalTimes += ( (time_cur + time_prev) * wrong) + time_cur;
            }

        }
        return totalTimes;
    }

}
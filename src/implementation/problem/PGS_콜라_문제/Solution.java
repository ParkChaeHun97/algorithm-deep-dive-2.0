package implementation.problem.PGS_콜라_문제;

// 진짜 비용 (a - b): a병을 주고 b병을 돌려받으므로, 교환 1번당 실제 줄어드는 병은 a - b개
// 최소 잔여량 (b): 마지막으로 교환을 성공했으면, 방금 돌려받은 b병은 절대 쓸 수 없는 최소 잔여량으로 남는다
// 총 교환 횟수: 처음 가진 n병 중 끝까지 남을 b병을 제외한 n - b병만 소모할 수 있으므로, (n - b) / (a - b)번 교환하게 된다.
class Solution {
    public int solution(int a, int b, int n) {
        return (n - b) / (a - b) * b;
    }
}

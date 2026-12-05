package implementation.problem.PGS_이진_변환_반복하기;

// 1. 1의 갯수 세기
// 2. 0을 제거한 갯수 -> s.length - 1의 갯수
// 3. 이진수로 변환하기 -> s에 다시 적용

class Solution {
    public int[] solution(String s) {
        int count = 0;
        int zeroRemove = 0;

        while(!s.equals("1")) {
            int oneCount = 0;

            for(int i = 0; i < s.length(); i++) {
                if(s.charAt(i) == '1') oneCount++;
            }

            zeroRemove += s.length() - oneCount;
            s = Integer.toBinaryString(oneCount);
            count++;

        }

        return new int[]{count, zeroRemove};
    }
}
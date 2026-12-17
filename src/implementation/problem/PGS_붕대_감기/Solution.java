package implementation.problem.PGS_붕대_감기;

class Solution {
    public int solution(int[] bandage, int health, int[][] attacks) {
        // bandage는 [시전 시간, 초당 회복량, 추가 회복량]
        // attacks[i]는 [공격 시간, 피해량]

        int cHealth = health;
        int prevAttackTime = attacks[0][0];
        cHealth -= attacks[0][1];

        // 첫 공격에 쓰러지면 -1 반환
        if(cHealth <= 0) return -1;

        for (int i = 1; i < attacks.length; i++) {

            int cAttackTime = attacks[i][0]; // 현재 공격 타임

            // bandage는 [시전 시간, 초당 회복량, 추가 회복량]
            // 공격을 하기 전까지 회복량 구하기

            // 3에서 8까지 회복을 성공함.
            int continuous = cAttackTime - prevAttackTime - 1 ;

            // 추가 회복 =  continuous / 시전 시간 * 추가회복량
            int addtion = (continuous / bandage[0]) * bandage[2] ;
            // 그냥 회복 = continuous * 초당회복량
            int just = continuous * bandage[1];

            // 체력에 두 회복을 합하기

            if(addtion < 0) addtion = 0;
            if(just < 0) just = 0;

            cHealth += addtion + just;

            // 최대 체력을 넘지 않게 조정
            if(cHealth > health) cHealth = health;


            // 현재 데미지 만큼 깎기
            cHealth -= attacks[i][1];
            if(cHealth <= 0) return -1;
            prevAttackTime = cAttackTime;

        }

        return cHealth;



    }
}

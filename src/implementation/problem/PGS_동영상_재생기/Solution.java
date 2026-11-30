package implementation.problem.PGS_동영상_재생기;


// video_len = 비디오 길이
// pos = 기능이 수행되기 직전 재생 위치
// op_start = 오프닝 시작 시각
// opend = 오프닝 끝나는 시각

// command[] = 사용자의 입력 배열

// 기능
// 10초 전으로 이동 = "prev"
// 10초 후로 이동  = "next"
// 오프닝 건너뛰기 = op_start <= 재생 위치 <= op_end 인경우 자동으로 op_end로 이동




class Solution {
    public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
        // int로 모두 변환
        int i_pos = toIntMin(pos);
        int i_op_start = toIntMin(op_start);
        int i_op_end = toIntMin(op_end);
        int i_video_len = toIntMin(video_len);

        if (isOpning(i_pos, i_op_start, i_op_end)) {
            i_pos = i_op_end;
        }

        for (String str : commands) {

            // 명령어가 next면 -> 10초 건너뛰기
            if (str.equals("next")) {
                i_pos += 10;
                // video_len보다 크면
                if (i_video_len < i_pos) { // video_len 으로 갱신
                    i_pos = i_video_len;
                }
            }else {
                i_pos -= 10;
                // 0보다 작으면?
                if (0 > i_pos) { // 0으로 갱신
                    i_pos = 0;
                }
            }

            // 명령 실행 후 오프닝 구간이면 건너뛰기
            if (isOpning(i_pos, i_op_start, i_op_end)) {
                i_pos = i_op_end;
            }

        }

        return toStringTime(i_pos);


    }


    // 1. 문자열 -> 숫자 분으로 만드는 함수
    static int toIntMin(String time) {
        String[] split = time.split(":");
        return (Integer.parseInt(split[0]) * 60) + Integer.parseInt(split[1]);
    }
    // 2. 숫자 -> 문자열 시각으로 만드는 함수

    static String toStringTime(int time) {
        int hour = time / 60;
        int min = time % 60;

        String s_hour = hour < 10 ? "0" + String.valueOf(hour) : String.valueOf(hour);
        String s_min = min < 10 ? "0" + String.valueOf(min) : String.valueOf(min);

        return s_hour + ":" + s_min;
    }

    // 3. 오프닝을 진행하는 중인지 확인 하는 함수
    static boolean isOpning(int pos, int op_start, int op_end) {
        System.out.println(op_start + " " + pos + " " + op_end);
        if(pos >= op_start && pos <= op_end) return true;
        return false;

    }

}

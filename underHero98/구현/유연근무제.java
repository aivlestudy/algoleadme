import java.util.*;
class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int answer = 0;
        
        boolean[] w = new boolean[7];
        
        w[7 - startday] = true; // 일요일
        if (startday == 7) {
            w[6] = true;        // 일요일 시작이면 토요일은 6일 뒤
        } else {
        w[6 - startday] = true;
        }
        for (int i = 0; i < timelogs.length; i++) {
            int cnt = 0;
            int time = 0;

            time = schedules[i] + 10;
            if (time / 10 % 10 == 6) {
                time += 40;
            }

            for (int j = 0; j < 7; j++) {

                if (!w[j] && time >= timelogs[i][j]) {
                    cnt++;
                }
            }
            if (cnt == 5) answer++;
        }
        return answer;
    }
}

import java.util.*;

class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int result = 0;
        
        for(int i = 0; i < timelogs.length; i++){
            // time = 출근 인정 시각
            int time = schedules[i] + 10;
            
            // 분이 60이상일 경우 +40
            if(time % 100 >= 60) {
                time += 40;
            }
            
            boolean ok = true;
            int day = startday;
            
            for(int j = 0; j < timelogs[i].length; j++){
                if (day != 6 && day != 7) {   // 평일만
                        if(timelogs[i][j] > time) {
                            ok = false;
                            break;
                        }
                    }
                    day++;                
                    if (day > 7) day = 1; 
                }
                
                if(ok){
                    result++;
                }
        }
        return result;
    }
}
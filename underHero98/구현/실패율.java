import java.util.*;
class Solution {
    public int[] solution(int N, int[] stages) {
        int[] answer = new int[N];
        Map<Integer, Double> map = new HashMap<>();
        
        for(int i = 1; i <= N; i++) map.put(i,0.0); // 초기화
        
        // 실패율 = 스테이지에 도달했으나 아직 클리어하지 못한 플레이어의 수 / 스테이지에 도달한 플레이어 수
        
        int len = stages.length;
        int stageLen = len; // 분모
        
        for(int i  = 1;  i <= N; i++){
            int cnt = 0; // 분자
            for(int j = 0; j < len; j++){
                if(i == stages[j]){
                    cnt++;
                }
            }
            double failPercent = 0.0; // 실패율
            if(stageLen > 0){ // 분모 0 방지
                failPercent = (double) cnt / stageLen;
            }
            map.put(i, failPercent); // key: 스테이지, value: 실패율
            stageLen-=cnt;
        }
        
        int maxkey = 0; // 실패율높은 스테이지 최댓값
        for(int i = 0; i < N; i++){
            double maxNum = -1.0; // 실패율 최댓값
            for(int j = 1; j <= N; j++){
                double tmp = map.get(j);
                if(tmp > maxNum){
                maxNum = tmp;
                maxkey = j;
                }    
            }
            answer[i] = maxkey;
            map.put(maxkey, -1.0); // 뽑은 스테이지는 제외
        }
        
        return answer;
    }
}

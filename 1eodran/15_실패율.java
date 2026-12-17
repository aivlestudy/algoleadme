import java.util.*;

class Solution {
    public int[] solution(int N, int[] stages) {
        int[] answer = new int[N];
        int[] sum = new int[N];
        int users = stages.length;
        Map<Integer, Double> map = new HashMap<>();

        //sum배열에 stage별 머무른 사용자 수 넣기
        for(int i=0; i<users; i++){
            for(int j=0; j<N; j++){
                if(stages[i]==j+1){
                    sum[j]++;
                }
            }
        }

        //map에 실패율 넣기
        int tmp = 0;
        for(int i=0; i<sum.length; i++){
            double rate = 0;
            if(users - tmp >0){ //도달한 사람이 아무도 없으면 0/0
                rate = (double)sum[i]/(users-tmp);
            }
            map.put(i+1, rate);
            tmp+=sum[i];
        }

        //정렬
        for(int k = 0; k<N; k++){
            int best = 0;
            double max = -1;
            for(int i=1; i<=N; i++){
                if(map.get(i) > max) {
                    max = map.get(i);
                    best = i;
                }
            }
            answer[k] = best;
            map.put(best, -1.0);
        }


        return answer;
    }
}

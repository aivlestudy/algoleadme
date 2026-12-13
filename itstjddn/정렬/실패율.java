import java.util.*;

class Solution {
    public int[] solution(int N, int[] stages) {
        int[] result = new int[N];
        int[] count = new int[N+2]; // 0스테이지 +다깬사람까지 포함하여 +2
        
        
        for(int i = 0; i < stages.length; i++) { 
            count[stages[i]]++;   // 각 스테이지에 머물러있는 유저 수 넣기
        }
        double[] fail = new double[N + 1];  
        int r = stages.length;        // 지금 스테이지에 도달한 사람 수

        for (int i = 1; i <= N; i++) {
            if (r == 0) {
                fail[i] = 0;                // 0으로 나누기 방지
            } else {
                // 스테이지마다 실패율 넣기 (플레이어 수 / 총 인원)
                fail[i] = (double) count[i] / r;   
            }
            r -= count[i];          // 이전 스테이지 인원 빼고 다음 스테이지 실패율 구하기
        }
        
        // 스테이지 번호 넣기 1부터 N까지
        for (int i = 0; i < N; i++) {
            result[i] = i + 1;
        }

        // 실패율 높은 순으로 버블 정렬
        for (int i = 0; i < N - 1; i++) {
            for (int j = 0; j < N - 1 - i; j++) {
                // 뒤가 더 크면 자리 바꾸기
                if (fail[result[j]] < fail[result[j + 1]]) { 
                    int tmp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = tmp;
                }
            }
        }
        return result;
    }
}
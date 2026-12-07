import java.util.*;

class Solution {
    public int[] solution(int[] lottos, int[] win_nums) {
        int count = 0;
        int zero = 0;
        
        // 알아볼 수 없는 번호 0 을 미리찾아서 후에 더하기
        for(int i = 0; i < lottos.length; i++){
            if(lottos[i] == 0){
                zero++;
                continue;
            }
            // 당첨번호와 내 번호 비교해 count 올리기 
            for(int j = 0; j < win_nums.length; j++){
                if(lottos[i] == win_nums[j]){
                    count++;
                }
            }
        }   
        
        // rank 메서드를 만들어 당첨순위를 배열에 넣기
        return new int[]{ rank(count+zero), rank(count) };
       }
      
        private int rank(int n){
            if(n == 6){
                return 1;
            }else if(n == 5){
                return 2;
            }else if(n == 4){
                return 3;
            }else if(n == 3){
                return 4;
            }else if(n == 2){
                return 5;
            }else{
                return 6;
            }
        }
}
class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int result = 0;


        //각 직원을 기준으로 평일 timelogs가 schedules+10보다 작은지 확인
        for(int i=0; i<schedules.length; i++){
            int tmp = startday; //날짜++
            int cnt = 0; //지각 안한 날짜
            int time = 0;
            if((schedules[i]/10)%10==5) time = schedules[i]+50;
            else time = schedules[i]+10; // 출근인정 시간

            for(int j=0; j<7; j++){
                if(tmp<6){ //평일
                    if(timelogs[i][j]<=time){//성공
                        cnt++;
                        if(tmp==7) tmp=0;
                        tmp++;
                    }
                    else {
                        if(tmp==7) tmp=0;
                        tmp++; //실패
                    }
                }
                else { //주말
                    if(tmp==7) tmp=0;
                    tmp++;
                }

                if(j==6&&cnt==5){
                    result++;
                }
            }
        }



        return result;
    }
}
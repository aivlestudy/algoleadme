class Solution {
    public int[] solution(int[] lottos, int[] win_nums) {
        int[] answer = {};
        int cnt = 0; //기본 맞춘값
        int cnt2 = 0; //lottos 0값 저장
        int high =0;
        int low =0;


        for(int i=0; i<lottos.length; i++){
            //lottos값이 0이면 cnt2++
            if(lottos[i]==0) cnt2++;
                // 0이 아니면 win_nums와 비교해서 같은게 있으면 cnt++
            else{
                for(int j=0; j<win_nums.length; j++){
                    if(lottos[i]==win_nums[j]) cnt++;
                }
            }

        }

        //순위
        if(cnt==0 || cnt==1) low = 6;
        else low = 7-cnt;
        if(cnt+cnt2==0||cnt+cnt2==1) high=6;
        else high = 7-(cnt+cnt2);


        answer = new int[]{high, low};
        return answer;
    }
}

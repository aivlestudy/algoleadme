class Solution {
    int solution(int[][] land) {
        int answer = -1;

        //2행부터 시작헤서 윗행에서 가장 큰값을 내 행에 다 더하기
        for(int i=1; i<land.length; i++){
            for(int j=0; j<4; j++){ //현재행 4개를 보면서
                int max = 0;
                for(int k=0; k<4; k++){ //윗줄 3개랑 비교
                    if(j!=k){
                        max = Math.max(max, land[i-1][k]);
                    }
                }
                land[i][j]+=max;
            }
        }

        //각 행중에서 가장 큰값
        for(int i : land[land.length-1]){
            answer = Math.max(answer, i);
        }

        return answer;
    }
}

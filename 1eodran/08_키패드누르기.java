class Solution {
    static int compare(int curr, int currL, int currR){
        int[][] cnt = new int[3][];

        //0은 키패드상 11로
        if(curr==0) curr = 11;
        else if(currL==0) currL = 11;
        else if(currR==0) currR = 11;
        //행, 열 cnt에 넣기
        cnt[0] = new int[]{(curr-1)/3, (curr-1)%3};
        cnt[1] = new int[]{(currL-1)/3, (currL-1)%3};
        cnt[2] = new int[]{(currR-1)/3, (currR-1)%3};

        //만약 거리가 같으면 hand 기준
        int distL = Math.abs(cnt[0][0]-cnt[1][0]) + Math.abs(cnt[0][1]-cnt[1][1]);
        int distR = Math.abs(cnt[0][0]-cnt[2][0]) + Math.abs(cnt[0][1]-cnt[2][1]);

        if(distL == distR) return 0;  //같으면 hand 기준
        else if(distL < distR) return 1; //L
        else return 2; //R

    }


    public String solution(int[] numbers, String hand) {
        String answer = "";
        int currL = 10; //*
        int currR = 12; //#

        for(int i=0; i< numbers.length; i++){
            int curr = numbers[i];
            //1,4,7이면 L, 이동
            if(curr==1||curr==4||curr==7){
                answer+="L";
                currL=curr;
            }
            //3,6,9이면 R, 이동
            else if(curr==3||curr==6||curr==9){
                answer+="R";
                currR=curr;
            }
            //2,5,8,0이면 가까운 순
            else{
                //같으면
                int comp = compare(curr,currL,currR);
                if(comp==1||(comp==0 && hand.equals("left"))){
                    answer+="L";
                    currL = curr;
                }
                else if(comp=2 || (comp==0 && hand.equals("right")))
                    answer+="R";
                    currR=curr;
                }
            }
        }


        return answer;
    }
}

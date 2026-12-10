class Solution {
    public int[] solution(String[] wallpaper) {

        //wallpaper 탐색
        //가장 작은 x,y 가장 큰 x,y 업데이트

        int lux=0, luy=0, rdx=0, rdy=0;
        int row=0, col=0, row2=1, col2=1;
        int init=0;
        for(int i=0; i<wallpaper.length; i++){
            col=0;
            col2=1;
            for(int j=0; j<wallpaper[0].length(); j++){

                if(wallpaper[i].charAt(j)=='#'){//파일이 있으면
                    //init x, y
                    if(init==0){
                        lux = row;
                        luy = col;
                        rdx = row2;
                        rdy = col2;
                        init=1;
                    }

                    //x값 업데이트
                    if(row<=lux) lux = row;
                    else if(row2>=rdx) rdx = row2;

                    //y값 업데이트
                    if(col<=luy) luy = col;
                    else if(col2>=rdy) rdy = col2;

                    col++;
                    col2++;
                }
                else{
                    col++;
                    col2++;
                }

            }

            row++;
            row2++;
        }

        int[] answer = {lux,luy,rdx,rdy};

        return answer;
    }
}
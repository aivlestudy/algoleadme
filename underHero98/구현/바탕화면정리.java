import java.util.*;

class Solution {
    public int[] solution(String[] wallpaper) {
        int[] answer = new int[4];

        int[][] arr = new int[wallpaper.length][wallpaper[0].length()];
        for(int i = 0; i < wallpaper.length; i++){
            for(int j = 0; j < wallpaper[0].length();j++){
                if(wallpaper[i].charAt(j) == '.') arr[i][j] = 0;
                if(wallpaper[i].charAt(j) == '#') arr[i][j] = 1;
            }
        }
        //시작위치
        int srx = 0;
        int scy = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[0].length; j++){
                if(arr[i][j]==1){
                    srx = i;
                    break;
                }
            }
        }
        for(int i = 0; i < arr[0].length; i++){
            for(int j = 0; j < arr.length; j++){
                if(arr[j][i]==1){
                    scy=i;
                    break;
                }
            }
        }
        answer[2] = srx+1;
        answer[3] = scy+1;
        //끝위치
        int erx = 0;
        int ecy = 0;
        for(int i = arr.length-1; i >= 0;i--){
            for(int j = arr[0].length-1; j>=0; j--){
                if(arr[i][j]==1){
                    erx = i;
                    break;
                }
            }
        }
        for(int i = arr[0].length-1; i >= 0 ; i--){
            for(int j = arr.length-1; j >=0; j--){
                if(arr[j][i]==1){
                    ecy = i;
                    break;
                }
            }
        }
        answer[0] = erx;
        answer[1] = ecy;
        return answer;
    }
}

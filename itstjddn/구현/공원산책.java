import java.util.*;

class Solution {
    public int[] solution(String[] park, String[] routes) {
        int row = park.length;
        int col = park[0].length();
        int h = 0;
        int w = 0;
        
        // 시작위치 먼저 찾기
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                if(park[i].charAt(j) == 'S'){
                    h = i;
                    w = j;
                }
            }
        }
        
        for(int i = 0; i < routes.length; i++){
            String[] route = routes[i].split(" ");
            String op = route[0];
            int n = Integer.parseInt(route[1]);
            
            // N,S,W,E 이동칸 지정 (동서=dw, 남북=dh)
            int dh = 0;
            int dw = 0;
            if(op.equals("N")){
                dh = -1;
            }else if(op.equals("S")){
                dh = 1;
            }else if(op.equals("W")){
                dw = -1;
            }else if(op.equals("E")){
                dw = 1;
            }
            
            // 임시 위치
            int r1 = h;
            int r2 = w;
            boolean ok = true;
            
            // 한 칸씩 이동하며 검사
            for(int k = 0; k < n; k++){
                r1 += dh; 
                r2 += dw;
                
                // 공원 밖이거나 장애물이면 명령 무시
                if(r1 < 0 || r2 < 0 || r1 >= row || r2 >= col ||
                   park[r1].charAt(r2) == 'X'){
                    ok = false;
                    break;
                }
            }
            
            if(ok){
                h = r1;
                w = r2;
            }
            
        }
        return new int[] {h, w};
    }
}
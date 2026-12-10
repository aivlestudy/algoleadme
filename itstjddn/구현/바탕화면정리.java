import java.util.*;

class Solution {
    public int[] solution(String[] wallpaper) {
        // 최솟값은 큰 수에서 시작
        int lux = Integer.MAX_VALUE;
        int luy = Integer.MAX_VALUE;
        int rdx = 0;
        int rdy = 0;
        
        
        for(int i = 0; i < wallpaper.length; i++){   
            for(int j = 0; j < wallpaper[i].length(); j++){
                // 반복문 돌려 # 찾아서 최댓값 최솟값 구하기
                if(wallpaper[i].charAt(j) == '#') {
                    // 드래그 시작점 
                    lux = Math.min(lux, i);
                    luy = Math.min(luy, j);

                    // 끝점: 파일 칸이 드래그 네모 안에 통째로 들어가야 선택됨
                    // → 칸의 오른쪽 아래 꼭짓점까지 끌어야 하므로 +1
                    rdx = Math.max(rdx, i + 1);
                    rdy = Math.max(rdy, j + 1);
                }
            }
        }
        return new int[]{lux, luy, rdx, rdy};
    }
}
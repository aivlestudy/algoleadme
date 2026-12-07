import java.util.*;

class Solution {
    public int solution(int n, int w, int num) {
        int h = n / w;
        if (n % w != 0) h++;
        int count = 0;
        int[][] box = new int[h][w];

        // 상자 모든 개수 쌓기
        int k = 1;   // 지금 넣을 상자 번호
        for (int row = 0; row < h; row++) {
            if (row % 2 == 0) {
                // 짝수층은 왼쪽에서 오른쪽으로
                for (int col = 0; col < w; col++) {
                    if (k <= n) {
                        box[row][col] = k;
                        k++;
                    }
                }
            } else {
                // 홀수층은 오른쪽에서 왼쪽으로
                for (int col = w - 1; col >= 0; col--) {
                    if (k <= n) {
                        box[row][col] = k;
                        k++;
                    }
                }
            }
        }

        // 꺼내야 하는 상자 위치 찾아서 a, b에 저장 
        int a = 0;
        int b = 0;
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                if (box[i][j] == num) {
                    a = i;
                    b = j;
                }
            }
        }

        // a층부터 맨 위층까지, 같은 열b에서 상자가 있는 층 뽑기
        for (int i = a; i < h; i++) {
            if (box[i][b] != 0) {
                count++;
            }
        }
        return count;
    }
}
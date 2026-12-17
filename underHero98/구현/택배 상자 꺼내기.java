import java.util.Arrays;

class Solution {
    public int solution(int n, int w, int num) {
        int answer = 0;
        int row; // row = 2차원배열 행수
        if (n % w != 0) {
            row = n / w + 1;
        } else {
            row = n / w;
        }
        int[][] arr = new int[row][w];

        input(row - 1, w, n, arr); // 택배쌓기 함수
        
        for(int i = 0; i < arr.length; i++){
            for(int j =0; j < w; j++){
                if(arr[i][j]==num){
                    answer++;
                    for(int k = i - 1; k >= 0;k--){
                        if(arr[k][j]!=0) answer++;
                    }
                }
            }
        }
        return answer;

    }

    public static void input(int x, int w, int n, int[][] arr) {

        int start = 1;

        while (start <= n) { // n 초과할때까지
            // →↑←↑ 반복
            
            // 오른쪽으로
            for(int i = 0; i < w; i++){
                if (start>n) break; // n초과면 중지
                arr[x][i] = start;
                start++;
            }
            // 위로
            x--;
            // 왼쪽으로,
            for(int i = w-1; i >= 0; i--){
                if (start>n) break; // n초과면 중지
                arr[x][i] = start;
                start++;
            }
            // 위로
            x--;
        }

    }
}

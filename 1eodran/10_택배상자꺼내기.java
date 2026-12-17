class Solution {
    public int solution(int n, int w, int num) {
        int h = 0;
        if (n % w != 0) h = n / w + 1;
        else h = n / w;
        int[][] arr = new int[w][h];
        int box = 1;
        int result = 0;

        // 상자 쌓기
        for (int i = 0; i < h; i++) {
            //순방향(짝수 행)
            if (i % 2 == 0) {
                for (int j = 0; j < w; j++) {
                    if (box > n) arr[j][i] = 0;
                    else {
                        arr[j][i] = box;
                        box++;
                    }
                }
            }
            //역방향(홀수 행)
            else {
                for (int k = w - 1; k >= 0; k--) {
                    if (box > n) arr[k][i] = 0;
                    else {
                        arr[k][i] = box;
                        box++;
                    }
                }
            }
        }

        int start_cnt = 0;
        //꺼내야하는 상자 수 count
        for (int i = 0; i < w; i++) {
            for (int j = 0; j < h; j++) {
                //찾으면 h끝날때까지 있는 상자 count
                if (arr[i][j] == num) {
                    start_cnt = 1;
                }
                if (start_cnt == 1 && arr[i][j] != 0) result++;

                if (start_cnt == 1 && j == h - 1) return result;
            }
        }

        return -1;
    }
}

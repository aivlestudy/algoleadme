class Solution {
    public int solution(int n, int w, int num) {
        /*
            4 3 2 1 - 4층
        1 2 3 4 5 6 - 3층
        6 5 4 3 2 1 - 2층
        1 2 3 4 5 6 - 1층
        */

        int answer;
        int my_floor = num%w==0 ? num/w : num/w+1; // 1층~
        int my_col = num%w==0? w : num%w;  // 1~w열
        int last_floor = n%w==0 ? n/w : n/w+1;
        int last_col = n%w==0? w : n%w;

        // 맨 윗 줄 같은 열에 택배가 있는지
        if (my_floor%2 == last_floor%2) {  // 택배 진행 방향 같음
            if (my_col <= last_col) answer = last_floor-my_floor+1;
            else answer = last_floor-my_floor;
        }
        else {  // 방향 다름
            last_col = w-last_col+1;   // 방향 뒤집어줌
            if (my_col >= last_col) answer = last_floor-my_floor+1;
            else answer = last_floor-my_floor;
        }

        return answer;
    }
}
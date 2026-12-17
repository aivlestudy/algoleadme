import java.util.*;

class Solution {
    public int solution(int[][] board, int[] moves) {
        int answer = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        int cnt = 0;

        for(int i=0; i<moves.length; i++){
            for(int j=0; j< board.length; j++){
                int tmp = moves[i]-1;
                if(board[j][tmp]!=0){
                    //하나 뽑으면 0으로 바꾸고 break
                    //if 맨위랑 같으면 둘다 사라지고 cnt++
                    if(!stack.isEmpty() && stack.peek()==board[j][tmp]){
                        stack.pop();
                        cnt++;
                    }
                    //else 다르면 그냥 쌓기
                    else{
                        stack.push(board[j][tmp]);
                    }
                    board[j][tmp]=0;
                    break;
                }
            }
        }

        answer = cnt*2; //터진 개수
        return answer;
    }
}

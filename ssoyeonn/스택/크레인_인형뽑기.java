import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int solution(int[][] board, int[] moves) {
        Deque<Integer> stack = new ArrayDeque<>();
        int cnt = 0;

        for (int m: moves) {
            for (int row=0; row<board.length; row++) {
                int doll = board[row][m-1];
                if (doll != 0) {
                    if (!stack.isEmpty() && stack.peekLast() == doll) {
                        stack.pollLast();
                        cnt += 2;
                    }
                    else {
                        stack.offerLast(doll);
                    }
                    board[row][m-1] = 0;  // 인형 뽑았으므로 0
                    break;
                }
            }
        }

        return cnt;
    }
}
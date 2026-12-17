class Solution {
    public int solution(int[][] board, int[] moves) {
        int [] store=new int[moves.length];
        int result=0;
        int k=0;
        for (int i=0;i<moves.length;i++){
            for (int j=0;i<board.length;j++){
                if (board[j][moves[i]-1]==0){
                    continue;
                }
                else {
                    store[i]=board[j][moves[i]-1];
                    board[j][moves[i]-1]=0;

                    if (k>0&&store[k-1]==store[i]) {
                        k--;
                        result+=2;
                    }
                    else{
                        store[k]=store[i];
                        k++;
                    }
                    break;
                }
            }
        }
        return result;
    }
}

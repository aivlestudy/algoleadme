class Solution {
    public int solution(int n, int w, int num) {
        int h=n/w+1;
        int[][] box=new int[h][w];

        int cnt = 1;
        int row = 0;
        int col = 0;

        for (int i=0;i<h;i++){
            if (i%2==0){
                for (int j=0;j<w && cnt<=n;j++){
                    box[i][j]=cnt;

                    if (cnt==num) {
                        row=i;
                        col=j;
                    }
                    cnt++;


                }
            }
            else{
                for (int j=w-1;j>=0 && cnt<=n;j--){
                    box[i][j]=cnt;

                    if (cnt==num) {
                        row=i;
                        col=j;
                    }
                    cnt++;


                }
            }
        }
        int results=0;

        for(int k=row;k<h;k++){
            if(box[k][col]==0){
                break;
            }
            results++;

        }
        return results;
    }
}
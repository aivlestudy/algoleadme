class Solution {
    public int[] solution(int[] lottos, int[] win_nums) {
        int[] results=new int[2];
        int[] rank=new int[2];

        for (int i=0;i<win_nums.length;i++){
            for (int j=0;j<win_nums.length;j++){
                if (lottos[i]==win_nums[j]){
                    results[0]+=1;
                    break;
                }
            }
            if (lottos[i]==0){
                results[1]+=1;
            }
        }
        results[1]=results[0]+results[1];
        rank[0]=Math.min(7-results[1], 6);
        rank[1]=Math.min(7-results[0], 6);
        return rank;
    }
}
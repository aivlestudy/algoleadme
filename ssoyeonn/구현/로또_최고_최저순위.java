import java.util.*;
import java.util.stream.*;

class Solution {
    public int[] solution(int[] lottos, int[] win_nums) {
        int commonCnt =0;
        int zeros = 0;

        for (int l:lottos) {
            if (l == 0) zeros += 1;
            for(int w: win_nums) {
                if (l==w) {
                    commonCnt += 1;
                    break;
                }
            }
        }

        int lowestPlace = Math.min(7-commonCnt, 6);

        // 낙서된 숫자가 전부 당첨 숫자일 경우 최고 순위 도달
        int highestPlace = Math.min(7-(commonCnt+zeros), 6);

        int[] answer = {highestPlace, lowestPlace};
        return answer;
    }
}
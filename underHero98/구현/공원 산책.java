import java.util.*;

class Solution {
    public static int[][] arr;
    public static int x, y;

    public int[] solution(String[] park, String[] routes) {
        int[] answer = {};
        arr = new int[park.length][park[0].length()];
        convert(park);
        find(routes);
        answer = new int[]{x, y};
        return answer;
    }
    public static void convert(String[] park) {
        for (int i = 0; i < park.length; i++) {
            for (int j = 0; j < park[0].length(); j++) {
                if (park[i].charAt(j) == 'S') {
                    arr[i][j] = 1;
                    x = i;
                    y = j;
                } else if (park[i].charAt(j) == 'X') {
                    arr[i][j] = -1;
                } else {
                    arr[i][j] = 0;
                }
            }
        }
    }
     public static void find(String[] routes) {
        for (String s : routes) {
            String[] str = s.split(" ");
            String s1 = str[0];
            int s2 = Integer.parseInt(str[1]);

            if (s1.equals("E")) {
                if (y + s2 >= arr[0].length) continue;
                boolean flag = false;
                for (int i = 1; i <= s2; i++) {
                    if (arr[x][y + i] == -1) {
                        flag = true;
                        break;
                    }
                }
                if (!flag) y = y + s2;
            }
            if (s1.equals("W")) {
                if (y - s2 < 0) continue;
                boolean flag = false;
                for (int i = 1; i <= s2; i++) {
                    if (arr[x][y - i] == -1) {
                        flag = true;
                        break;
                    }
                }
                if (!flag) y = y - s2;
            }
            if (s1.equals("N")) {
                if (x - s2 < 0) continue;
                boolean flag = false;
                for (int i = 1; i <= s2; i++) {
                    if (arr[x - i][y] == -1) {
                        flag = true;
                        break;
                    }
                }
                if (!flag) x = x - s2;
            }
            if (s1.equals("S")) {
                if (x + s2 >= arr.length) continue;
                boolean flag = false;
                for (int i = 1; i <= s2; i++) {
                    if (arr[x + i][y] == -1) {
                        flag = true;
                        break;
                    }
                }
                if (!flag) x = x + s2;
            }
        }
    }
}

import java.util.*;

class Solution {
    public String solution(int[] numbers, String hand) {
        String answer = "";
        if (hand.startsWith("r")) hand = "R";
        if (hand.startsWith("l")) hand = "L";

        int leftHand = 10;
        int rightHand = 12;
        for (int num : numbers) {
            if (num == 1 || num == 4 || num == 7) {
                leftHand = num;
                answer += "L";
            } else if (num == 3 || num == 6 || num == 9) {
                rightHand = num;
                answer += "R";
            }
            if (num == 2 || num == 5 || num == 8 || num == 0) {
                // leftHand, rightHand로 2580에 어디에 가까운지
                int left = bfs(leftHand, num);
                int right = bfs(rightHand, num);
                if (left > right) {
                    rightHand = num;
                    answer += "R";
                } else if (left < right) {
                    leftHand = num;
                    answer += "L";
                } else {
                    if (hand.equals("R")) {
                        rightHand = num;
                    } else {
                        leftHand = num;
                    }
                    answer += hand;
                }
            }
        }
        return answer;
    }

    public static int bfs(int start, int target) {
        Deque<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[4][3];

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if (start == keypad[i][j]) {
                    q.offerLast(new int[]{i, j, 0});
                    visited[i][j] = true;
                }
            }
        }

        while (!q.isEmpty()) {
            int[] node = q.pollFirst();
            int x = node[0];
            int y = node[1];
            int dist = node[2];

            if (target == keypad[x][y]) return dist;

            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx < 0 || nx >= 4 || ny < 0 || ny >= 3) continue;
                if (visited[nx][ny]) continue;
                visited[nx][ny] = true;
                q.offerLast(new int[]{nx, ny, dist + 1});
            }

        }
        return -1;
    }

    public static int[][] keypad = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}, {10, 0, 12}};
}

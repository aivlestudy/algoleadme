class Solution {
    public int[] solution(String[] park, String[] routes) {
        int row = -1;
        int col = -1;
        int h = park.length;
        int w = park[0].length();

        // 시작 위치 찾기
        for (int i=0; i<h; i++) {
            for (int j=0; j<w; j++) {
                if (park[i].charAt(j) == 'S'){
                    row = i;
                    col = j;
                }
            }
            if (row != -1) break;
        }

        for (String r: routes) {
            // route대로 이동 가능한지 체크 & row/col 갱신

            boolean passable = true;  // 장애물 없는지

            String[] opN = r.split(" ");
            String op = opN[0]; // 이동 방향
            int n = Integer.parseInt(opN[1]);   // 이동 거리

            if (op.equals("E")) {
                if(col + n >= w) continue;   // 공원 밖으로 나감
                for (int i=1; i<=n; i++) {   // 한 칸씩 움직이면서 장애물 체크
                    if (park[row].charAt(col+i) == 'X') {
                        passable = false;   // 장애물 있으므로 못 지나감
                        break;
                    }
                }
                if (!passable) continue;   // 통행 불가라면 다음 route로 넘어감
                col += n;   // 통행 가능하다면 이동
            }

            else if (op.equals("W")) {
                if (col-n < 0) continue;
                for (int i=1; i<=n; i++) {
                    if (park[row].charAt(col-i) == 'X') {
                        passable = false;
                        break;
                    }
                }
                if (!passable) continue;
                col -= n;
            }

            else if (op.equals("N")) {
                if (row-n < 0) continue;
                for (int i=1; i<=n; i++) {
                    if (park[row-i].charAt(col) == 'X') {
                        passable = false;
                        break;
                    }
                }
                if (!passable) continue;
                row -= n;
            }

            else {   // S
                if (row+n >= h) continue;
                for (int i=1; i<=n; i++) {
                    if (park[row+i].charAt(col) == 'X') {
                        passable = false;
                        break;
                    }
                }
                if (!passable) continue;
                row += n;
            }
        }

        int[] answer = {row, col};
        return answer;
    }
}
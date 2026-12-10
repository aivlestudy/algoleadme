class Solution {
    public int[] solution(String[] park, String[] routes) {
        int[] answer = {};
        char[][] park2 = new char[park.length][];

        //park 2차원 배열로
        for(int i=0; i<park.length; i++){
            park2[i] = park[i].toCharArray();
        }

        int raw = park2.length;
        int col = park2[0].length;
        int r = 0; //현재 행
        int c = 0; //현재 열

        //S 위치 찾기
        for(int i=0; i<raw; i++){ //행
            for(int j=0; j<col; j++){ //열
                if(park2[i][j] == 'S'){
                    r = i;
                    c = j;
                }
            }
        }

        //routes 하나씩 이동
        for(String route: routes){
            boolean state = true;

            String tmp[] = route.split(" ");
            String dir = tmp[0];
            int val = Integer.parseInt(tmp[1]);

            if(dir.equals("E")){
                if(c+val>=col) continue; //공원밖으로 나가면
                for(int i=1; i<=val; i++){
                    if(park2[r][c+i] == 'X'){
                        state = false;
                        break;
                    }
                }
                if(!state) continue;
                c+=val;
            }
            else if(dir.equals("W")){
                if(c-val<0) continue; //공원밖으로 나가면
                for(int i=1; i<=val; i++){
                    if(park2[r][c-i] == 'X'){
                        state = false;
                        break;
                    }
                }
                if(!state) continue;
                c-=val;
            }
            else if(dir.equals("S")){
                if(r+val>=raw) continue; //공원밖으로 나가면
                for(int i=1; i<=val; i++){
                    if(park2[r+i][c] == 'X'){
                        state = false;
                        break;
                    }
                }
                if(!state) continue;
                r+=val;
            }
            else if(dir.equals("N")){
                if(r-val<0) continue; //공원밖으로 나가면
                for(int i=1; i<=val; i++){
                    if(park2[r-i][c] == 'X'){
                        state = false;
                        break;
                    }
                }
                if(!state) continue;
                r-=val;
            }
        }
        answer = new int[]{r, c};

        return answer;
    }
}

//다음에 다시 풀기
/*dy = {-1, 1, 0, 0}, dx = {0, 0, -1, 1}    // N, S, W, E 순서
공원에서 S 찾기 → (y, x)

명령마다:
    d = "NSWE"에서 방향 글자의 위치
    n = 칸 수
    (ny, nx) = (y, x)        // 임시 위치
    ok = true
    n번 반복:
        한 칸 이동: ny += dy[d], nx += dx[d]
        공원 밖이거나 X면:
            ok = false
            멈춤
    ok가 true면:
        (y, x) = (ny, nx)    // 진짜 이동

[y, x] 반환*/

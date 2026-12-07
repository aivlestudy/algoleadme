import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int n = id_list.length;
        boolean[][] check = new boolean[n][n]; // a가b를 신고했는지 확인
        int[] count = new int[n]; // 신고 당한 횟수
        
        // a = 신고한, b = 신고 당한
        for(int i = 0; i < report.length; i++){
            String[] parts = report[i].split(" ");
            int a = idx(id_list, parts[0]);
            int b = idx(id_list, parts[1]);
            
            // 처음 신고한 경우 count++
            if(!check[a][b]){
                check[a][b] = true;
                count[b]++;
            }
        }
        
        // i가j를 신고를 했는지 && j가 정지됐으면 결과에 ++;
        int[] answer = new int[n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(check[i][j] && count[j] >= k){
                    answer[i]++;
                }
            }
        }
        return answer;
    }
    
    // 유저가 신고한 id를 찾아 인덱스 찾기 + 신고당한 id도 인덱스 찾기
    int idx(String[] id_list, String name) {
        for(int i = 0; i < id_list.length; i++){
            if(id_list[i].equals(name)){
                return i;
            }
        }
        return -1;
    }
    
}
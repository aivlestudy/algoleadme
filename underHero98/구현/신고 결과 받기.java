import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int[] answer = new int[id_list.length];
        Map<String, Set<String>> map = new HashMap<>();
        Map<String, Integer> cnt = new HashMap<>();

        // 초기화
        for (String id : id_list) {
            map.put(id, new HashSet<>());
            cnt.put(id, 0);
        }

        
        for (String str : report) {
            String[] s = str.split(" ");
            String s1 = s[0]; // 신고한사람
            String s2 = s[1]; // 신고당한사람

            // map.get(s1)로 s1의 신고 대상 집합을 꺼내 s2를 추가한다.
            // s2가 새로 들어가면 add()가 true를 반환한다.
            // 같은 사람이 같은 대상을 또 신고하면 false를 반환한다.
            if (map.get(s1).add(s2)) { //
                cnt.put(s2, cnt.get(s2) + 1); // 처음 들어온 신고만 반영해 s2가 신고당한 횟수를 1 올린다.
            }
        }

        for (int i = 0; i < id_list.length; i++) {
            String id = id_list[i];

            for(String str : map.get(id)){ // Set 꺼내기
                if(cnt.get(str) >= k) answer[i]++;
            }
        }
        return answer;
    }
}

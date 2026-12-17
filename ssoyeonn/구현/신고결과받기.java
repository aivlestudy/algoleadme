import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        Map<String, Integer> map = new HashMap<>();

        // 여러 번 신고 제거
        Set<String> set = new HashSet<>(Arrays.asList(report));

        // 신고당한 횟수
        for (String s : set) {
            int cnt = 1;
            String reported = s.split(" ")[1];
            if (map.containsKey(reported)) {
                cnt = map.get(reported) + 1;    // 이미 신고당한 적 있으면 횟수+1
            }
            map.put(reported, cnt);
        }

        // 메일 보내기
        int[] answer = new int[id_list.length];
        List<String> id = Arrays.asList(id_list);

        for (String s : set) {
            String reporter = s.split(" ")[0];
            String reported = s.split(" ")[1];

            Integer idx = id.indexOf(reporter);

            if (map.get(reported) >= k) {
                answer[idx] += 1;
            }
        }

        return answer;
    }
}
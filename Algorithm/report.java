import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int n = id_list.length;
        HashSet<String>[] reporting = new HashSet[n];
        HashMap<String, Integer> idMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            reporting[i] = new HashSet<>();
            idMap.put(id_list[i], i);
        }

        int[] reported = new int[n];
        int[] answer = new int[n];

        for (int i = 0; i < report.length; i++) {
            String r = report[i];
            String[] temp = r.split(" ");

            int from = idMap.get(temp[0]);
            int to = idMap.get(temp[1]);

            if (reporting[from].add(temp[1])) {
                reported[to]++;
            }
        }

        for (int i = 0; i < n; i++) {
            for (String target : reporting[i]) {
                if (reported[idMap.get(target)] >= k) {
                    answer[i]++;
                }
            }
        }

        return answer;
    }
}

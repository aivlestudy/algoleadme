import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        List<Set<Integer>> list = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        int[] count = new int[id_list.length]; // 신고받은 횟수
        int[] result = new int[id_list.length]; // 받은 메일 수

        //map, list 초기화
        for(int i=0; i<id_list.length; i++){
            map.put(id_list[i], i); //이름 : id
            list.add(new HashSet<>());
        }

        //report 신고자 대상자 분리 및 list에 넣기
        for(String r : report){
            String[] tmp = r.split(" ");
            int from = map.get(tmp[0]); //신고자
            int to = map.get(tmp[1]); //대상자
            list.get(from).add(to); //list에 넣기
        }

        //count 신고받은 횟수 세기
        for(int i=0; i< list.size(); i++){
            for(int target : list.get(i)){
                count[target]++;
            }
        }

        //k에 충족하는 대상자 찾기
        //신고자별로 k에 충족하는 대상자 몇명 신고했는지 count
        for(int i=0; i< list.size(); i++){
            for(int target : list.get(i)){
                if(count[target]>=k){
                    result[i]++;
                }
            }
        }

        return result;
    }
}

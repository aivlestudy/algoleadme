import java.util.*;

class Solution {
    public String solution(String[] survey, int[] choices) {
        String result = "";
        Map<String, Integer> map = new HashMap<>();
        map.put("R", 0);
        map.put("T", 0);
        map.put("C", 0);
        map.put("F", 0);
        map.put("J", 0);
        map.put("M", 0);
        map.put("A", 0);
        map.put("N", 0);

        for(int i=0; i< survey.length; i++)
        {
            String[] tmp = survey[i].split("");
            String a = tmp[0];
            String b = tmp[1];
            int c = choices[i];

            //if choices가 1,2,3이면 a에 해당되는 것에 cnt
            if(c<=3){
                map.put(a, map.get(a)+(4-c));
            }
            //else 4,5,6이면 b에 해당되는 것에 cnt
            else if(c>=5&&c<=7){
                map.put(b, map.get(b)+(c-4));
            }
        }

        result += comp(map, "R","T");
        result += comp(map, "C","F");
        result += comp(map, "J","M");
        result += comp(map, "A","N");


        return result;
    }

    //큰 값 비교
    public static String comp(Map<String, Integer> map, String a, String b){
        if(map.get(a)>map.get(b)){
            return a;
        }
        else if(map.get(a)<map.get(b)){
            return b;
        }
        else{ //같으면 사전순, 메서드 else로 끝나게
            return a;
        }
    }
}
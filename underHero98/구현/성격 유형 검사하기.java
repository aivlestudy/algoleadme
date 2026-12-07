import java.util.*;
class Solution {
    public String solution(String[] survey, int[] choices) {
        Map<String, int[]> map = new HashMap<>();
        map.put("RT", new int[]{0,0});
        map.put("CF", new int[]{0,0});
        map.put("JM", new int[]{0,0});
        map.put("AN", new int[]{0,0});
        StringBuilder answer = new StringBuilder();
        
        for(int i = 0; i < survey.length; i++){
            int choice = choices[i];
            if(choice==4) continue;
            String s = survey[i];

            int index = 0;
            if(choice > 4) index = 1;

            if(!map.containsKey(s)){
                s = new StringBuilder(s).reverse().toString();
                index = 1 - index;
            }
            map.get(s)[index] += Math.abs(choice-4);
        }
        for (String key : new String[]{"RT", "CF", "JM", "AN"}) {
            int[] scores = map.get(key);

            if (scores[0] >= scores[1]) {
                answer.append(key.charAt(0));
            } else {
                answer.append(key.charAt(1));
            }
        }
        return answer.toString();
    }
}

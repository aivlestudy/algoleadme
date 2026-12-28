import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {


        Map<Integer, Integer> map = new TreeMap<>(); //시간 값
        Map<Integer, Integer> cnt = new HashMap<>(); //out 하는지 채크

        //records split해서 map에 넣기
        for(int i=0; i< records.length; i++){
            String[] tmp = records[i].split(" ");
            String[] tmp2 = tmp[0].split(":");
            int time = Integer.parseInt(tmp2[0])*60+Integer.parseInt(tmp2[1]);
            int car = Integer.parseInt(tmp[1]);
            String check = tmp[2];

            //만약에 IN 이면 - 붙여서 넣기
            if(check.equals("IN")){
                map.put(car, map.getOrDefault(car,0)-time);
                cnt.put(car, cnt.getOrDefault(car, 0) + 1);
            }
            //만약에 OUT 이면 + 로 넣기
            else if(check.equals("OUT")){
                map.put(car, map.getOrDefault(car,0)+time);
                cnt.put(car, cnt.getOrDefault(car, 0) + 1);
            }
        }

        for(int car : map.keySet()){
            if(cnt.get(car)%2==1){ //out 안하면
                map.put(car, map.get(car) + 23*60+59); //23:59 out
            }
        }


        //map의 key 별로 value 시간을 통해 요금 계산
        int[] result = new int[map.size()];
        int c = 0;
        for(int car : map.keySet()){
            if(fees[0]<=map.get(car)){
                result[c++] = fees[1]+ (int) (Math.ceil((double)(map.get(car)-fees[0]) / fees[2])) * fees[3];
            }
            else{
                result[c++] = fees[1];
            }
        }



        return result;

    }
}

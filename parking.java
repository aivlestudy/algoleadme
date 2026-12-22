import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {

        Map <Integer, Integer> inTime=new HashMap<>();    //차량 번호 | 최근 입차 시간
        Map <Integer, Integer> totalTime=new TreeMap<>(); //차량 번호 | 누적 시간

        for (String record:records) {
            String[] data=record.split(" ");   // 시간 | 번호 | 입차
            String[] time=data[0].split(":");

            int minute=Integer.parseInt(time[0])*60+Integer.parseInt(time[1]); //시간을 분으로 변경 (18시 -> 1080)  
            int carNum=Integer.parseInt(data[1]);

            if (data[2].equals("IN")) {   // 입차인 경우, 시간 입력
                inTime.put(carNum, minute);
            }
            else { //출차인 경우, 입력된 시간 가져와서 계산
                int duration=minute-inTime.get(carNum);
                totalTime.put(carNum,totalTime.getOrDefault(carNum, 0)+duration);
                inTime.remove(carNum);
            }
        }

        // 출차하지 않은 경우
        for (int carNum:inTime.keySet()) {
            int duration=1439-inTime.get(carNum);
            totalTime.put(carNum,totalTime.getOrDefault(carNum,0)+duration);
        }

        // 요금 계산
        int[] answer=new int[totalTime.size()];
        int index=0;

        for (int total:totalTime.values()) {
            int fee=fees[1];

            if (total>fees[0]) {
                fee+=(int) Math.ceil((double)(total-fees[0])/fees[2])*fees[3];
            }
            answer[index++]=fee;
        }
        return answer;
    }
}
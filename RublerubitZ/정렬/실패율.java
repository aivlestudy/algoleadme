import java.util.Arrays;

class Solution {
    public int[] solution(int N, int[] stages) {

        int[] stuck = new int[N + 2];
        for (int s : stages) {
            stuck[s]++;
        }

        double[] rate = new double[N + 1];
        int reached = stages.length;    // 1번 스테이지는 모두 도달

        for (int i = 1; i <= N; i++) {
            if (reached > 0) {
                rate[i] = (double) stuck[i] / reached;
            }
            reached = reached - stuck[i];   // i에서 멈춘 사람은 다음 스테이지에 못 감
        }

        Integer[] order = new Integer[N];
        for (int i = 0; i < N; i++) {
            order[i] = i + 1;
        }

        Arrays.sort(order, (a, b) -> {
            if (rate[a] != rate[b]) {
                return Double.compare(rate[b], rate[a]);   // 실패율 높은 순
            }
            return a - b;                                  // 같으면 번호 작은 순
        });

        int[] answer = new int[N];
        for (int i = 0; i < N; i++) {
            answer[i] = order[i];
        }
        return answer;
    }
}

//함수 solution(N, stages):
//멈춘수 ← 크기 N+2짜리 0 배열
//stages의 각 s에 대해: 멈춘수[s] += 1
//
//도달 ← stages 길이            // 1번 스테이지는 모두 도달
//i를 1부터 N까지 반복:
//    만약 도달 > 0 이면: 실패율[i] ← 멈춘수[i] / 도달   // 아니면 0 그대로
//    도달 ← 도달 - 멈춘수[i]    // i에서 멈춘 사람은 다음 스테이지에 도달 못함
//
//번호 ← [1, 2, ..., N]
//번호를 정렬:
//    실패율이 다르면 → 실패율 높은 순
//    실패율이 같으면 → 번호 작은 순
//
//정렬된 번호 반환

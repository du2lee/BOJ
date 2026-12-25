import java.util.*;

public class 결제처리대기시간의합최소화 {
    static long solution(int[] processingTimes) {

        // 문제: 결제 처리 대기시간의 합 최소화
        //
        // 여러 고객의 결제 처리 시간이 processingTimes에 주어집니다.
        // 한 번에 한 고객의 결제만 처리할 수 있습니다.
        //
        // 고객의 처리 순서를 정할 수 있을 때,
        // 모든 고객의 결제가 완료될 때까지 걸린 시간의 합을
        // 최솟값으로 만들어 반환하세요.
        //
        // 각 고객의 대기시간은 해당 고객의 결제가 완료된 시각입니다.
        // 첫 번째 고객은 처리 시간만큼 기다리고,
        // 두 번째 고객은 첫 번째와 자신의 처리 시간이 합쳐진 만큼 기다립니다.
        //
        // 예시
        //
        // processingTimes = {3, 1, 2}
        //
        // 처리 순서를 {1, 2, 3}으로 정하면:
        //
        // 첫 번째 고객 완료: 1
        // 두 번째 고객 완료: 1 + 2 = 3
        // 세 번째 고객 완료: 1 + 2 + 3 = 6
        //
        // 전체 합: 1 + 3 + 6 = 10
        //
        // 가능한 처리 순서 중 전체 완료 시간의 합이
        // 가장 작아지는 값을 반환하세요.
        //
        // 제한 조건
        // - 1 <= processingTimes.length <= 200,000
        // - 1 <= processingTimes[i] <= 1,000,000,000
        // - 결과는 int 범위를 넘을 수 있습니다.

        // 이건 너무 쉬운문제, 핵심 아이디어 : 짧은 사람 먼저 처리하면 됨

        long sum = 0;
        long answer = 0;

        Arrays.sort(processingTimes);

        for(int i = 0 ; i < processingTimes.length; i++){
            
            sum += processingTimes[i];
            answer += sum;
        }

        return answer;
    }

    static void run(int[] processingTimes, long expected) {
        long actual = solution(processingTimes);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{3, 1, 2},
            10L
        );

        run(
            new int[]{5},
            5L
        );

        run(
            new int[]{1, 2, 3, 4},
            20L
        );

        run(
            new int[]{10, 1, 10},
            33L
        );

        run(
            new int[]{
                1_000_000_000,
                1_000_000_000,
                1_000_000_000
            },
            6_000_000_000L
        );
    }
}
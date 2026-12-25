import java.util.*;

public class 결제승인단계에도달하는방법의수 {
    static long solution(int steps) {

        // 문제: 결제 승인 단계에 도달하는 방법의 수
        //
        // 결제 승인 화면까지 총 steps개의 단계가 있습니다.
        //
        // 한 번에 1단계 또는 2단계씩 이동할 수 있을 때,
        // 0단계에서 시작해 정확히 steps단계에 도달하는
        // 방법의 수를 반환하세요.
        //
        // 예시
        //
        // steps = 3
        //
        // 가능한 방법:
        //
        // 1 + 1 + 1
        // 1 + 2
        // 2 + 1
        //
        // 따라서 결과는 3입니다.
        //
        // steps = 4라면:
        //
        // 1 + 1 + 1 + 1
        // 1 + 1 + 2
        // 1 + 2 + 1
        // 2 + 1 + 1
        // 2 + 2
        //
        // 따라서 결과는 5입니다.
        //
        // 제한 조건
        // - 1 <= steps <= 90
        // - 결과는 long 범위 안에 있습니다.

        // 이제 dp 구만..! 이건 기본문제라서 내가 잘 알지
        long[] dp = new long[steps + 2];

        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 2;

        for(int i = 3 ; i < steps + 1 ; i++){
            dp[i] = dp[i - 2] + dp[i - 1];
        }

        return dp[steps];
    }

    static void run(int steps, long expected) {
        long actual = solution(steps);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(1, 1L);
        run(2, 2L);
        run(3, 3L);
        run(4, 5L);
        run(5, 8L);
        run(10, 89L);
    }
}
import java.util.*;

public class 연속되지않은결제혜택의최대합 {
    static long solution(int[] rewards) {

        // 문제: 연속되지 않은 결제 혜택의 최대 합
        //
        // rewards[i]는 i번째 날에 받을 수 있는 결제 혜택입니다.
        //
        // 여러 날의 혜택을 선택할 수 있지만,
        // 연속된 두 날의 혜택을 동시에 선택할 수는 없습니다.
        //
        // 선택한 혜택의 합을 최대로 만들어 반환하세요.
        //
        // 예시
        //
        // rewards = {1, 2, 3, 1}
        //
        // 1번째 날과 3번째 날을 선택하면:
        // 1 + 3 = 4
        //
        // 따라서 최대 합은 4입니다.
        //
        // rewards = {2, 7, 9, 3, 1}이라면:
        // 2 + 9 + 1 = 12
        //
        // 따라서 최대 합은 12입니다.
        //
        // 제한 조건
        // - 1 <= rewards.length <= 200,000
        // - 1 <= rewards[i] <= 1,000,000,000
        // - 결과는 int 범위를 넘을 수 있습니다.

        long[] dp = new long[rewards.length + 1];

        dp[0] = 0;
        dp[1] = rewards[0];

        for(int i = 2; i < rewards.length + 1; i++)
            dp[i] = Math.max(dp[i - 2] + rewards[i - 1], dp[i - 1]);

        return dp[rewards.length];
    }

    static void run(int[] rewards, long expected) {
        long actual = solution(rewards);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{1, 2, 3, 1},
            4L
        );

        run(
            new int[]{2, 7, 9, 3, 1},
            12L
        );

        run(
            new int[]{5},
            5L
        );

        run(
            new int[]{5, 1, 1, 5},
            10L
        );

        run(
            new int[]{10, 1, 10, 1, 10},
            30L
        );
    }
}
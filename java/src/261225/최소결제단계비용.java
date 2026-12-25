import java.util.*;

public class 최소결제단계비용 {
    static long solution(int[] fees) {

        // 문제: 최소 결제 단계 비용
        //
        // 결제 과정에는 여러 단계가 있고,
        // 각 단계에 진입할 때 필요한 비용이 fees에 담겨 있습니다.
        //
        // fees[i]는 i번 단계에 올라갈 때 지불하는 비용입니다.
        //
        // 시작 위치는 첫 번째 단계 바로 앞입니다.
        // 시작할 때 0번 단계 또는 1번 단계로 이동할 수 있습니다.
        //
        // 한 번에 1단계 또는 2단계씩 이동할 수 있습니다.
        // 마지막 단계까지 도착한 뒤, 마지막 단계 다음 위치에 도착하면
        // 결제가 완료됩니다.
        //
        // 결제를 완료하기 위해 지불해야 하는 최소 비용을 반환하세요.
        //
        // 예시
        //
        // fees = {10, 15, 20}
        //
        // 1번 단계로 바로 이동:
        // 15를 지불하고 마지막 단계 다음으로 이동 가능
        //
        // 따라서 최소 비용은 15입니다.
        //
        // 제한 조건
        // - 2 <= fees.length <= 100,000
        // - 1 <= fees[i] <= 1,000,000,000
        // - 결과는 int 범위를 넘을 수 있습니다.

        long[] dp = new long[fees.length];

        dp[0] = fees[0];
        dp[1] = fees[1];

        for(int i = 2; i < fees.length; i++){

            dp[i] = Math.min(dp[i - 2], dp[i - 1]) + fees[i];
        }

        return Math.min(dp[fees.length - 1], dp[fees.length - 2]);
    }

    static void run(int[] fees, long expected) {
        long actual = solution(fees);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{10, 15, 20},
            15L
        );

        run(
            new int[]{10, 20},
            10L
        );

        run(
            new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1},
            6L
        );

        run(
            new int[]{5, 5, 5, 5},
            10L
        );

        run(
            new int[]{1_000_000_000, 1_000_000_000},
            1_000_000_000L
        );
    }
}
import java.util.*;

public class 목표결제금액을만드는최소쿠폰수 {
    static int solution(int[] coins, int target) {

        // 문제: 목표 결제 금액을 만드는 최소 쿠폰 수
        //
        // 사용할 수 있는 쿠폰 금액이 coins 배열에 주어집니다.
        // 각 쿠폰은 여러 번 사용할 수 있습니다.
        //
        // 쿠폰을 사용해 정확히 target 금액을 만들 때,
        // 필요한 쿠폰의 최소 개수를 반환하세요.
        //
        // 금액을 만들 수 없다면 -1을 반환합니다.
        //
        // 예시
        //
        // coins = {1, 2, 5}, target = 11
        //
        // 5 + 5 + 1 = 11
        //
        // 총 3개의 쿠폰이 필요하므로 결과는 3입니다.
        //
        // coins = {2}, target = 3
        //
        // 어떤 방법으로도 3을 만들 수 없으므로 -1입니다.
        //
        // 제한 조건
        // - 1 <= coins.length <= 100
        // - 1 <= coins[i] <= 10,000
        // - 1 <= target <= 100,000
        // - 같은 금액의 쿠폰이 중복해서 주어질 수 있습니다.

        int[] dp = new int[target + 1];
        Arrays.fill(dp, target + 1);

        dp[0] = 0;

        for(int i = 1; i < target + 1; i++){
            for(int coin : coins){
                if(i < coin)
                    continue;

                if(dp[i - coin] == target + 1)
                    continue;

                dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }

        if(dp[target] == target + 1)
            dp[target] = -1;

        return dp[target];
    }

    static void run(int[] coins, int target, int expected) {
        int actual = solution(coins, target);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{1, 2, 5},
            11,
            3
        );

        run(
            new int[]{2},
            3,
            -1
        );

        run(
            new int[]{2, 3, 7},
            12,
            3
        );

        run(
            new int[]{5, 10, 25},
            30,
            2
        );

        run(
            new int[]{1},
            100,
            100
        );
    }
}
import java.util.*;

public class 예산안에서최대결제혜택얻기 {
    static long solution(
        int[] costs,
        int[] benefits,
        int budget
    ) {

        // 문제: 예산 안에서 최대 결제 혜택 얻기
        //
        // 여러 상품의 가격이 costs에,
        // 각 상품을 구매했을 때 얻는 혜택이 benefits에 담겨 있습니다.
        //
        // costs[i]와 benefits[i]는 같은 상품을 의미합니다.
        //
        // 예산 budget 안에서 상품을 일부 선택해 구매할 때,
        // 얻을 수 있는 혜택의 최대 합을 반환하세요.
        //
        // 각 상품은 최대 한 번만 구매할 수 있습니다.
        //
        // 예시
        //
        // costs = {3, 2, 4}
        // benefits = {5, 3, 6}
        // budget = 5
        //
        // 0번 상품과 1번 상품을 선택하면:
        // 비용: 3 + 2 = 5
        // 혜택: 5 + 3 = 8
        //
        // 따라서 최대 혜택은 8입니다.
        //
        // 제한 조건
        // - 1 <= costs.length == benefits.length <= 100
        // - 1 <= costs[i] <= 100,000
        // - 1 <= benefits[i] <= 1,000,000,000
        // - 0 <= budget <= 100,000
        // - 각 상품은 최대 한 번만 선택할 수 있습니다.
        // - 결과는 long 범위 안에 있습니다.

        int len = costs.length;
        long[] dp = new long[budget + 1];

        for(int i = 0; i < len; i++){
            int cost = costs[i];
            int benefit = benefits[i];

            for(int money = budget; money > 0 ; money--){
                if(cost > money)
                    continue;

                dp[money] = Math.max(dp[money], dp[money - cost] + benefit);
            }
        }

        return dp[budget];
    }

    static void run(
        int[] costs,
        int[] benefits,
        int budget,
        long expected
    ) {
        long actual = solution(costs, benefits, budget);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{3, 2, 4},
            new int[]{5, 3, 6},
            5,
            8L
        );

        run(
            new int[]{2, 3, 4},
            new int[]{4, 5, 7},
            6,
            11L
        );

        run(
            new int[]{1, 1, 1},
            new int[]{2, 3, 4},
            2,
            7L
        );

        run(
            new int[]{5, 6},
            new int[]{10, 12},
            3,
            0L
        );

        run(
            new int[]{10},
            new int[]{1_000_000_000},
            10,
            1_000_000_000L
        );
    }
}
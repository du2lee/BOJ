import java.util.*;

public class 예산안에서최대포인트얻기 {
    static long solution(
        int[] prices,
        int[] points,
        int budget
    ) {

        // 문제: 예산 안에서 최대 포인트 얻기 — 재풀이
        //
        // 상품의 가격이 prices에,
        // 상품 구매 시 얻는 포인트가 points에 담겨 있습니다.
        //
        // prices[i]와 points[i]는 같은 상품을 의미합니다.
        //
        // 예산 budget 이하로 상품을 선택해 구매할 때,
        // 얻을 수 있는 포인트의 최대 합을 반환하세요.
        //
        // 각 상품은 최대 한 번만 구매할 수 있습니다.
        //
        // 제한 조건
        // - 1 <= prices.length == points.length <= 100
        // - 1 <= prices[i] <= 100,000
        // - 1 <= points[i] <= 1,000,000,000
        // - 0 <= budget <= 100,000
        //
        // 예시
        //
        // prices = {3, 2, 4}
        // points = {5, 3, 6}
        // budget = 5
        //
        // 가격 3인 상품과 가격 2인 상품을 선택하면
        // 총 가격은 5, 총 포인트는 8입니다.

        long[] dp = new long[budget + 1];   // 최대혜택을 저장 하는 배열

        for(int i = 0; i < points.length; i++){
            int point = points[i];
            int price = prices[i];
            for(int money = budget; money > 0; money--){
                if(money < price)
                    continue;

                dp[money] = Math.max(dp[money], dp[money - price] + point);
            }
        }


        return dp[budget];
    }

    static void run(
        int[] prices,
        int[] points,
        int budget,
        long expected
    ) {
        long actual = solution(prices, points, budget);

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
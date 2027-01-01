import java.util.*;

public class 동일한금액의결제쿠폰만들기 {
    static int solution(int[] balances, long couponCount) {

        // 문제: 동일한 금액의 결제 쿠폰 만들기
        //
        // 여러 결제 프로모션의 잔여 예산이
        // 배열 balances에 담겨 있습니다.
        //
        // 각 프로모션의 잔여 예산을 사용하여
        // 동일한 금액의 결제 쿠폰을 couponCount개
        // 발급하려고 합니다.
        //
        // 다음 조건을 만족해야 합니다.
        //
        // 1. 모든 쿠폰의 금액은 동일해야 합니다.
        // 2. 쿠폰 금액은 1 이상의 정수입니다.
        // 3. 하나의 프로모션에서 여러 쿠폰을
        //    발급할 수 있습니다.
        // 4. 서로 다른 프로모션의 예산을 합쳐서
        //    하나의 쿠폰을 만들 수 없습니다.
        // 5. 남은 예산은 사용하지 않아도 됩니다.
        //
        // couponCount개의 쿠폰을 발급할 수 있는
        // 쿠폰 금액의 최댓값을 반환하세요.
        //
        // 조건을 만족하는 쿠폰을 발급할 수 없다면
        // 0을 반환합니다.
        //
        // 예시
        //
        // balances = {8, 11, 5}
        // couponCount = 5
        //
        // 쿠폰 금액을 4로 설정하면:
        //
        // 예산 8  → 쿠폰 2개
        // 예산 11 → 쿠폰 2개
        // 예산 5  → 쿠폰 1개
        //
        // 총 5개의 쿠폰을 발급할 수 있습니다.
        //
        // 쿠폰 금액을 5로 설정하면:
        //
        // 예산 8  → 쿠폰 1개
        // 예산 11 → 쿠폰 2개
        // 예산 5  → 쿠폰 1개
        //
        // 총 4개의 쿠폰만 발급할 수 있으므로
        // 조건을 만족하지 못합니다.
        //
        // 따라서 정답은 4입니다.
        //
        // 제한 조건
        // - 1 <= balances.length <= 200,000
        // - 1 <= balances[i] <= 1,000,000,000
        // - 1 <= couponCount <= 200,000,000,000,000
        // - balances는 정렬되어 있지 않을 수 있습니다.

        int len = balances.length;
        long left = 1;
        long right = (long) balances[0];

        for(int i = 0 ; i < len; i++)
            right = Math.max(right, (long)balances[i]);

        // 쿠폰 금액
        long answer = 0;

        while(left <= right){
            long mid = (left + right) / 2;

            long count = 0;

            for(int i = 0; i < len; i++)
                count += (long) balances[i] / mid;

            // 카운트가 기준보다 많다는것 몫이 많다는 것 left를 올려줘야 함
            if(count < couponCount)
                right = mid - 1;
            else{
                left = mid + 1;
                answer = Math.max(answer, mid);
            }
        }

        return (int)answer;
    }

    static void run(
        int[] balances,
        long couponCount,
        int expected
    ) {
        int actual = solution(balances, couponCount);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{8, 11, 5},
            5L,
            4
        );

        run(
            new int[]{5, 5},
            3L,
            2
        );

        run(
            new int[]{2, 3},
            6L,
            0
        );

        run(
            new int[]{10, 20, 30},
            1L,
            30
        );

        run(
            new int[]{7},
            2L,
            3
        );

        run(
            new int[]{
                1_000_000_000,
                1_000_000_000,
                1_000_000_000
            },
            3_000_000_000L,
            1
        );

        run(
            new int[]{1_000_000_000},
            1L,
            1_000_000_000
        );

        run(
            new int[]{1},
            2L,
            0
        );
    }
}
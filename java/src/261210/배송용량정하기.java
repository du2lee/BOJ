import java.util.*;

public class 배송용량정하기 {
    static long solution(int[] weights, int days) {

        // 문제: 배송 용량 정하기
        //
        // 배송해야 할 상품의 무게가 순서대로 담긴 배열 weights가 주어집니다.
        // 상품은 배열에 주어진 순서를 바꾸지 않고 앞에서부터 배송해야 합니다.
        //
        // 하루에 여러 상품을 배송할 수 있지만,
        // 그날 배송하는 상품 무게의 합은 하루 배송 용량을 넘을 수 없습니다.
        //
        // 하나의 상품을 여러 날로 나눠 배송할 수 없으며,
        // 하루가 끝나면 다음 상품부터 다음 날 배송합니다.
        //
        // 모든 상품을 days일 이내에 배송할 수 있는
        // 하루 배송 용량의 최솟값을 반환하세요.
        //
        // 예시
        // weights = [1, 2, 3, 4, 5], days = 3
        //
        // 배송 용량이 6이라면:
        // 1일차: [1, 2, 3] -> 합계 6
        // 2일차: [4]       -> 합계 4
        // 3일차: [5]       -> 합계 5
        //
        // 배송 용량을 5로 정하면 3일 이내에 배송할 수 없으므로
        // 최소 배송 용량은 6입니다.
        //
        // 제한 조건
        // - 1 <= weights.length <= 100,000
        // - 1 <= weights[i] <= 1,000,000,000
        // - 1 <= days <= weights.length
        // - 정답은 int 범위를 넘을 수 있습니다.

        long left = 0;
        long right = 0;

        int len = weights.length;

        // 하루치 최소 무게는 용량들의 최대 무게
        // 하루치 최대 무게는 용량들의 무게 합
        for(int i = 0; i < len; i++){
            left = Math.max(left, weights[i]);
            right += weights[i];
        }

        long answer = right;

        while(left < right){
            long mid = left + (right - left) / 2;

            int rDay = 1;
            long currentWeight = 0;

            for(int weight : weights){
                currentWeight += weight;

                if(currentWeight > mid){
                    currentWeight = weight;
                    rDay += 1;
                }
            }

            if(rDay > days)
                left = mid + 1;
            else{
                answer = Math.min(answer, mid);
                right = mid;
            }
        }

        return answer;
    }

    static void run(int[] weights, int days, long expected) {
        long actual = solution(weights, days);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{1, 2, 3, 4, 5},
            3,
            6L
        );

        run(
            new int[]{3, 2, 2, 4, 1, 4},
            3,
            6L
        );

        run(
            new int[]{5},
            1,
            5L
        );

        run(
            new int[]{2, 3, 4},
            3,
            4L
        );

        run(
            new int[]{
                1_000_000_000,
                1_000_000_000,
                1_000_000_000
            },
            1,
            3_000_000_000L
        );
    }
}
import java.util.*;

public class 목표매출을만든구간수 {
    static long solution(int[] sales, int target) {
        // 일별 매출 변동이 순서대로 담긴 정수 배열 sales와 목표 금액 target이 주어져.
        // sales에서 연속된 하루 이상의 합이 target과 같은 구간의 개수를 반환해. 구간의 시작일이나 종료일이 다르면 서로 다른 구간으로 세어.
        // sales에는 양수, 0, 음수가 들어갈 수 있어.

        // 1 ≤ sales.length ≤ 200,000
        // -1,000 ≤ sales[i] ≤ 1,000
        // -200,000,000 ≤ target ≤ 200,000,000
        // 결과가 int 범위를 넘을 수 있으므로 long으로 반환해.
        int len = sales.length;
        long[] sum = new long[len + 1]; // 하나씩 오른쪽으로 감

        long answer = 0;

        Map<Long, Long> map = new HashMap<>();

        map.put(0L, 1L);
        sum[0] = 0;

        for(int i = 1; i < len + 1 ; i++){
            int sale = sales[i - 1];
            sum[i] = sum[i - 1] + sale;

            // 확인
            if(map.containsKey(sum[i] - target))
                answer += map.get(sum[i] - target);

            if(!map.containsKey(sum[i]))
                map.put(sum[i], 1L);
            else
                map.put(sum[i], map.get(sum[i]) + 1);
        }

        return answer;
    }

    static void run(int[] sales, int target, long expected) {
        long actual = solution(sales, target);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(new int[]{1, 1, 1}, 2, 2L);
        run(new int[]{1, -1, 1}, 1, 3L);
        run(new int[]{0, 0, 0}, 0, 6L);
        run(new int[]{1, 2, 3}, 7, 0L);
        run(new int[]{-2}, -2, 1L);
    }
}
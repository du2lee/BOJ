import java.util.*;

public class 일별매출변동 {
    static long solution(int[] sales, int target) {

        // 문제
        // 일별 매출 변동이 sales에 순서대로 주어집니다.
        // 연속된 하루 이상의 매출 합이 target이 되는 구간의 개수를 반환하세요.
        //
        // 구간의 시작일이나 종료일이 다르면 서로 다른 구간입니다.
        // sales에는 양수, 0, 음수가 모두 포함될 수 있습니다.
        //
        // 예시
        // sales = {1, -1, 1}, target = 1
        //
        // 조건을 만족하는 구간:
        // [0, 0], [0, 2], [2, 2]
        //
        // 따라서 결과는 3입니다.
        //
        // 제한 조건
        // - 1 <= sales.length <= 200,000
        // - -1,000 <= sales[i] <= 1,000
        // - -200,000,000 <= target <= 200,000,000
        // - 결과는 long 범위를 넘을 수 있습니다.

        Map<Long, Long> count = new HashMap<>();

        count.put(0L, 1L);

        long answer = 0;

        long prefix = 0;

        for(int sale : sales){
            prefix += sale;

            long needed = prefix - target;

            answer += count.getOrDefault(needed, 0L);

            count.put(prefix, count.getOrDefault(prefix, 0L) + 1);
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
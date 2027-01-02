import java.util.*;

public class 목표매출을달성하는최소기간 {
    static int solution(int[] sales, long target) {

        // 문제: 목표 매출을 달성하는 최소 기간
        //
        // 일별 순매출이 sales 배열에 순서대로 주어집니다.
        //
        // 매출이 발생하면 양수,
        // 취소 및 환불이 발생하면 음수로 표시됩니다.
        //
        // 연속된 하루 이상의 기간을 선택하여
        // 해당 기간의 매출 합이 target 이상이 되도록
        // 만들려고 합니다.
        //
        // 조건을 만족하는 기간 중 가장 짧은 기간의
        // 길이를 반환하세요.
        //
        // 조건을 만족하는 기간이 없다면 -1을 반환합니다.
        //
        // 예시 1
        //
        // sales = {2, -1, 2}
        // target = 3
        //
        // 2 + (-1) + 2 = 3
        //
        // 따라서 정답은 3입니다.
        //
        // 예시 2
        //
        // sales = {84, -37, 32, 40, 95}
        // target = 167
        //
        // 32 + 40 + 95 = 167
        //
        // 따라서 정답은 3입니다.
        //
        // 제한 조건
        // - 1 <= sales.length <= 200,000
        // - -1,000,000,000 <= sales[i] <= 1,000,000,000
        // - 1 <= target <= 200,000,000,000,000
        // - 반드시 연속된 구간이어야 합니다.
        // - 매출 합이 target과 같아도 조건을 만족합니다.

        int len = sales.length;
        long[] sum = new long[len + 1];

        for(int i = 0; i < len; i++) {
            sum[i + 1] = sum[i] + sales[i];
        }

        int answer = Integer.MAX_VALUE;


        Deque<Integer> q = new ArrayDeque<>();

        for(int i = 0; i <= len; i++){
            // 비교해서 최소 기간 찾기
            while(!q.isEmpty() && sum[i] - sum[q.peekFirst()] >= target)
                answer = Math.min(answer, i - q.pollFirst());

            // 불리한 시작점 제거
            while(!q.isEmpty() && sum[i] <= sum[q.peekLast()])
                q.pollLast();
            
            // 현재 인덱스를 누적합 계산 후보군에 넣는다.
            q.offerLast(i);
        }

        if(answer == Integer.MAX_VALUE)
            return -1;

        return answer;
    }

    static void run(
        int[] sales,
        long target,
        int expected
    ) {
        int actual = solution(sales, target);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{2, -1, 2},
            3L,
            3
        );

        run(
            new int[]{84, -37, 32, 40, 95},
            167L,
            3
        );

        run(
            new int[]{1, 2},
            4L,
            -1
        );

        run(
            new int[]{1, -1, 5, -2, 3},
            3L,
            1
        );

        run(
            new int[]{-1, -2, -3},
            1L,
            -1
        );

        run(
            new int[]{1, 2, 3, 4, 5},
            9L,
            2
        );

        run(
            new int[]{-5, 4, -1, 4},
            7L,
            3
        );

        run(
            new int[]{
                1_000_000_000,
                1_000_000_000,
                1_000_000_000
            },
            3_000_000_000L,
            3
        );

        run(
            new int[]{5},
            5L,
            1
        );
    }
}
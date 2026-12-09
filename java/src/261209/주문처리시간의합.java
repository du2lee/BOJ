import java.util.*;

public class 주문처리시간의합 {
    static long solution(int[][] orders) {
        // 여러 주문의 처리 시작 시각과 완료 시각이 배열 orders로 주어져. 하나 이상의 주문이 처리 중이었던 시간의 총길이를 반환해.
        // 각 주문은 [start, end] 형태이며, start부터 end까지 처리돼. 여러 주문이 동시에 처리된 시간은 한 번만 세어.

        // 1 ≤ orders.length ≤ 200,000
        // 각 주문은 [start, end] 형태야.
        // -2,000,000,000 ≤ start < end ≤ 2,000,000,000
        // 주문은 시각순으로 정렬되어 있지 않을 수 있어.
        // 시간의 총길이는 int 범위를 넘을 수 있으므로 long으로 반환해.

        // 정렬
        Arrays.sort(orders, (a, b) -> {
            int compare = Integer.compare(a[0], b[0]);
            if(compare != 0)
                return compare;
            return Integer.compare(a[1], b[1]);
        });

        long start = orders[0][0];
        long end = orders[0][1];

        long answer = 0;

        
        for(int i = 1; i < orders.length; i++){

            long s = (long)orders[i][0];
            long e = (long)orders[i][1];

            // 이어지면
            if(end >= s){
                start = Math.min(start, s);
                end = Math.max(end, e);
            } else {    // 이어지지 않으면
                answer += (end - start);
                start = s;
                end = e;
            }
        }

        // 잔여 항목 계산
        answer += (end - start);

        return answer;
    }

    static void run(int[][] orders, long expected) {
        long actual = solution(orders);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{{1, 5}, {3, 7}, {9, 12}},
            9L
        );

        run(
            new int[][]{{1, 3}, {3, 5}},
            4L
        );

        run(
            new int[][]{{4, 5}, {1, 10}, {2, 3}},
            9L
        );

        run(
            new int[][]{{-2_000_000_000, 2_000_000_000}},
            4_000_000_000L
        );
    }
}
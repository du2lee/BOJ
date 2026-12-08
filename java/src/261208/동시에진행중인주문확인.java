import java.util.*;

public class 동시에진행중인주문확인 {
    static int solution(int[][] orders) {
        // 각 주문이 처리되기 시작한 시각과 완료된 시각이 배열 orders로 주어져. 동시에 처리 중인 주문의 최대 개수를 반환해.
        // 1 ≤ orders.length ≤ 200,000
        // 각 주문은 [start, end] 형태야.
        // 0 ≤ start < end ≤ 1,000,000,000
        // 입력된 주문이 시각순으로 정렬되어 있다는 보장은 없어.

        Arrays.sort(orders, (a, b) -> {
            int compare = Integer.compare(a[0], b[0]);
            if(compare != 0)
                return compare;
            return Integer.compare(a[1], b[1]);
        });

        PriorityQueue<Integer> q = new PriorityQueue<>();
        q.offer(orders[0][1]);
        
        int answer = 1;

        for(int i = 1; i < orders.length; i++){
            int start = orders[i][0];
            int end = orders[i][1];

            while(q.size() > 0){
                if(q.peek() > start)
                    break;
                q.poll();
            }
            q.offer(end);

            answer = Math.max(answer, q.size());
        }

        return answer;
    }

    static void run(int[][] orders, int expected) {
        int actual = solution(orders);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{{1, 4}, {2, 5}, {4, 7}, {4, 6}},
            3
        );

        run(
            new int[][]{{1, 2}, {2, 3}, {3, 4}},
            1
        );

        run(
            new int[][]{{0, 10}, {0, 10}, {0, 10}},
            3
        );

        run(
            new int[][]{{5, 8}, {1, 10}, {2, 3}, {4, 6}},
            3
        );

        run(
            new int[][]{{0, 1_000_000_000}},
            1
        );
    }
}
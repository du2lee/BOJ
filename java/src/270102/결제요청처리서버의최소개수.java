import java.util.*;

public class 결제요청처리서버의최소개수 {
    static int solution(int[][] requests) {

        // 문제: 결제 요청 처리 서버의 최소 개수
        //
        // 결제 요청의 처리 시작 시각과 종료 시각이
        // requests 배열에 주어집니다.
        //
        // requests[i] = {start, end}
        //
        // 각 결제 요청은 start 시각에 반드시 시작하여
        // end 시각까지 하나의 서버를 사용해야 합니다.
        //
        // 하나의 서버는 동시에 하나의 요청만
        // 처리할 수 있습니다.
        //
        // 기존 요청이 종료되는 시각에
        // 새로운 요청을 바로 처리할 수 있습니다.
        //
        // 모든 결제 요청을 지연 없이 처리하기 위해
        // 필요한 서버의 최소 개수를 반환하세요.
        //
        // 예시
        //
        // requests = {
        //     {1, 5},
        //     {2, 6},
        //     {4, 8},
        //     {5, 7}
        // }
        //
        // 서버 1: {1, 5}, {5, 7}
        // 서버 2: {2, 6}
        // 서버 3: {4, 8}
        //
        // 시각 4에는 세 개의 요청이 동시에 처리되므로
        // 최소 3개의 서버가 필요합니다.
        //
        // 따라서 정답은 3입니다.
        //
        // 제한 조건
        // - 1 <= requests.length <= 200,000
        // - requests[i].length == 2
        // - 0 <= start < end <= 1,000,000,000
        // - 동일한 시간의 요청이 존재할 수 있습니다.
        // - requests는 정렬되어 있지 않을 수 있습니다.

        // 시간복잡도 : nlog(n)
        // 공간복잡도 : n

        Arrays.sort(requests, (x, y) -> Integer.compare(x[0], y[0]));

        PriorityQueue<Integer> q = new PriorityQueue<>((x, y) -> Integer.compare(x, y));
        q.add(requests[0][1]);

        for(int i = 1; i < requests.length; i++){
            if(q.peek() <= requests[i][0])
                q.poll();

            q.add(requests[i][1]);
        }

        return q.size();
    }

    static void run(int[][] requests, int expected) {
        int actual = solution(requests);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{
                {1, 5},
                {2, 6},
                {4, 8},
                {5, 7}
            },
            3
        );

        run(
            new int[][]{
                {1, 3},
                {3, 5},
                {5, 7}
            },
            1
        );

        run(
            new int[][]{
                {1, 10},
                {2, 9},
                {3, 8},
                {4, 7}
            },
            4
        );

        run(
            new int[][]{
                {5, 8},
                {1, 4},
                {2, 6},
                {8, 10}
            },
            2
        );

        run(
            new int[][]{
                {1, 5},
                {1, 5},
                {1, 5}
            },
            3
        );

        run(
            new int[][]{
                {1, 10},
                {2, 3},
                {3, 4},
                {4, 5},
                {5, 6}
            },
            2
        );

        run(
            new int[][]{
                {0, 1_000_000_000}
            },
            1
        );
    }
}
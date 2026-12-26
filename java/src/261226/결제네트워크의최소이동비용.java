import java.util.*;

public class 결제네트워크의최소이동비용 {
    static class Edge{
        int cost;
        int to;

        public Edge(int to, int cost){
            this.to = to;
            this.cost = cost;
        }

        public int getCost(){
            return cost;
        }

        public int getTo(){
            return to;
        }
    }

    static long solution(
        int nodeCount,
        int[][] roads,
        int start,
        int target
    ) {

        // 문제: 결제 네트워크의 최소 이동 비용
        //
        // 결제 네트워크에는 nodeCount개의 지점이 있습니다.
        // 지점 번호는 0번부터 nodeCount - 1번까지입니다.
        //
        // roads[i] = {a, b, cost}는
        // a번 지점과 b번 지점이 양방향으로 연결되어 있고,
        // 이동 비용이 cost라는 뜻입니다.
        //
        // start 지점에서 target 지점까지 이동할 때
        // 필요한 최소 비용을 반환하세요.
        //
        // 같은 지점을 여러 번 지나갈 수 있지만,
        // 최소 비용을 구해야 합니다.
        //
        // target에 도달할 수 없다면 -1을 반환하세요.
        // start와 target이 같다면 비용은 0입니다.
        //
        // 예시
        //
        // nodeCount = 4
        // roads = {
        //     {0, 1, 4},
        //     {0, 2, 1},
        //     {2, 1, 2},
        //     {1, 3, 1},
        //     {2, 3, 5}
        // }
        //
        // 최소 경로:
        // 0 → 2 → 1 → 3
        //
        // 총비용:
        // 1 + 2 + 1 = 4
        //
        // 따라서 결과는 4입니다.
        //
        // 제한 조건
        // - 1 <= nodeCount <= 200,000
        // - 0 <= roads.length <= 300,000
        // - roads[i].length == 3
        // - 0 <= a, b < nodeCount
        // - a != b
        // - 1 <= cost <= 1,000,000,000
        // - 모든 cost는 양수입니다.

        List<Edge>[] map = new ArrayList[nodeCount];

        for (int i = 0; i < nodeCount; i++) {
            map[i] = new ArrayList<>();
        }

        for(int[] road : roads){
            map[road[0]].add(new Edge(road[1], road[2]));
            map[road[1]].add(new Edge(road[0], road[2]));
        }

        long[] answer = new long[nodeCount];
        Arrays.fill(answer, Long.MAX_VALUE);

        PriorityQueue<long[]> q = new PriorityQueue<>((x, y) -> Long.compare(x[1], y[1]));

        answer[start] = 0;
        q.offer(new long[]{start, answer[start]});

        while(!q.isEmpty()){
            long[] v = q.poll();
            int node = (int)v[0];
            long value = v[1];

            if(value != answer[node])
                continue;

            if(node == target)
                return value;

            for(Edge e : map[node]){
                if(e.getCost() + value < answer[e.getTo()]){
                    answer[e.getTo()] = e.getCost() + value;
                    q.offer(new long[]{e.getTo(), answer[e.getTo()]});
                }
            }

        }

        if(answer[target] == Long.MAX_VALUE)
            answer[target] = -1;

        return answer[target];
    }

    static void run(
        int nodeCount,
        int[][] roads,
        int start,
        int target,
        long expected
    ) {
        long actual =
            solution(nodeCount, roads, start, target);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            4,
            new int[][]{
                {0, 1, 4},
                {0, 2, 1},
                {2, 1, 2},
                {1, 3, 1},
                {2, 3, 5}
            },
            0,
            3,
            4L
        );

        run(
            4,
            new int[][]{
                {0, 1, 3},
                {1, 2, 4}
            },
            0,
            3,
            -1L
        );

        run(
            5,
            new int[][]{
                {0, 1, 10},
                {0, 2, 3},
                {2, 3, 4},
                {3, 4, 2},
                {1, 4, 1}
            },
            0,
            4,
            9L
        );

        run(
            3,
            new int[][]{
                {0, 1, 5},
                {1, 2, 7}
            },
            1,
            1,
            0L
        );

        run(
            2,
            new int[][]{
                {0, 1, 1_000_000_000}
            },
            0,
            1,
            1_000_000_000L
        );
    }
}
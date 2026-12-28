import java.util.*;

public class 모든결제지점에장애알림보내기 {
    static long solution(
        int nodeCount,
        int[][] connections,
        int start
    ) {

        // 문제: 모든 결제 지점에 장애 알림 보내기
        //
        // 결제 네트워크에는 nodeCount개의 지점이 있습니다.
        // 지점 번호는 0번부터 nodeCount - 1번까지입니다.
        //
        // connections[i] = {a, b, time}은
        // a번 지점에서 b번 지점으로 알림을 전달하는 데
        // time만큼 시간이 걸린다는 의미입니다.
        //
        // 연결은 단방향입니다.
        //
        // 알림을 받은 지점은 연결된 다른 지점들에
        // 동시에 알림을 전달할 수 있습니다.
        //
        // start 지점에서 최초로 알림을 보냈을 때,
        // 모든 지점이 알림을 받기까지 걸리는
        // 최소 시간을 반환하세요.
        //
        // 알림을 받지 못하는 지점이 하나라도 있다면
        // -1을 반환합니다.
        //
        // 예시
        //
        // nodeCount = 4
        // start = 0
        //
        // connections = {
        //     {0, 1, 2},
        //     {0, 2, 5},
        //     {1, 2, 1},
        //     {2, 3, 3}
        // }
        //
        // 각 지점이 최초로 알림을 받는 시각:
        //
        // 0번: 0
        // 1번: 2
        // 2번: 3
        // 3번: 6
        //
        // 따라서 정답은 6입니다.
        //
        // 제한 조건
        // - 1 <= nodeCount <= 200,000
        // - 0 <= connections.length <= 300,000
        // - connections[i].length == 3
        // - 0 <= a, b, start < nodeCount
        // - a != b
        // - 1 <= time <= 1,000,000,000
        // - 동일한 두 지점 사이에 여러 연결이 존재할 수 있습니다.
        // - 정답은 int 범위를 넘을 수 있습니다.

        List<Edge>[] graph = new ArrayList[nodeCount];

        long[] visited = new long[nodeCount];
        Arrays.fill(visited, Long.MAX_VALUE);

        for(int i = 0; i < nodeCount; i++)
            graph[i] = new ArrayList<>();

        for(int[] c : connections){
            graph[c[0]].add(new Edge(c[1], c[2]));
        }

        PriorityQueue<Edge> q = new PriorityQueue<>((x, y) -> Long.compare(x.getCost(), y.getCost()));

        q.add(new Edge(start, 0));
        visited[start] = 0;

        while(!q.isEmpty()){
            Edge edge = q.poll();

            if(edge.getCost() > visited[(int)edge.getNode()])
                continue;

            for(Edge e : graph[(int)edge.getNode()]){
                if(visited[(int)e.getNode()] > edge.getCost() + e.getCost()){
                    visited[(int)e.getNode()] = edge.getCost() + e.getCost();
                    q.add(new Edge(e.getNode(), edge.getCost() + e.getCost()));
                }
            }
        }

        long answer = -1;

        for(int i = 0; i < nodeCount; i++)
            answer = Math.max(visited[i], answer);

        if(answer == Long.MAX_VALUE)
            answer = -1;

        return answer;
    }

    public static class Edge{
        long node;
        long cost;

        public Edge(long node, long cost){
            this.node = node;
            this.cost = cost;
        }

        public long getNode(){
            return node;
        }

        public long getCost(){
            return cost;
        }
    }

    static void run(
        int nodeCount,
        int[][] connections,
        int start,
        long expected
    ) {
        long actual = solution(nodeCount, connections, start);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            4,
            new int[][]{
                {0, 1, 2},
                {0, 2, 5},
                {1, 2, 1},
                {2, 3, 3}
            },
            0,
            6L
        );

        run(
            3,
            new int[][]{
                {0, 1, 2},
                {2, 1, 3}
            },
            0,
            -1L
        );

        run(
            1,
            new int[][]{},
            0,
            0L
        );

        run(
            3,
            new int[][]{
                {0, 1, 2},
                {0, 1, 10},
                {1, 2, 3},
                {0, 2, 20}
            },
            0,
            5L
        );

        run(
            4,
            new int[][]{
                {0, 1, 1_000_000_000},
                {1, 2, 1_000_000_000},
                {2, 3, 1_000_000_000}
            },
            0,
            3_000_000_000L
        );

        run(
            4,
            new int[][]{
                {2, 0, 3},
                {2, 1, 1},
                {1, 3, 4},
                {0, 3, 1}
            },
            2,
            4L
        );
    }
}
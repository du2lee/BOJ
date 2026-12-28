import java.util.*;

public class 결제네트워크의최소이동비용 {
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
        // start에서 target까지 이동하는 데 필요한
        // 최소 비용을 반환하세요.
        //
        // 도달할 수 없다면 -1을 반환합니다.
        // start와 target이 같다면 0을 반환합니다.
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
        // start = 0, target = 3
        //
        // 최소 비용 경로: 0 → 2 → 1 → 3
        // 총비용: 1 + 2 + 1 = 4
        //
        // 제한 조건
        // - 1 <= nodeCount <= 200,000
        // - 0 <= roads.length <= 300,000
        // - roads[i].length == 3
        // - 0 <= a, b, start, target < nodeCount
        // - a != b
        // - 1 <= cost <= 1,000,000,000
        // - 정답은 int 범위를 넘을 수 있습니다.
        Map<Long, Long>[] graph = new Map[nodeCount];
        PriorityQueue<long[]> q = new PriorityQueue<>((x, y) -> Long.compare(x[1], y[1]));
        long[] visited = new long[nodeCount];
        Arrays.fill(visited, Long.MAX_VALUE);

        for(int i = 0; i < nodeCount; i++)
            graph[i] = new HashMap<>();

        for(int[] road : roads){
            if(graph[road[0]].getOrDefault((long)road[1], Long.MAX_VALUE) > road[2]){
                graph[road[0]].put((long)road[1], (long)road[2]);
                graph[road[1]].put((long)road[0], (long)road[2]);
            }
        }

        q.add(new long[]{start, 0});
        visited[start] = 0;

        while(!q.isEmpty()){
            long[] v = q.poll();

            if(visited[(int)v[0]] < v[1])
                continue;

            if(v[0] == target)
                break;

            for(long key : graph[(int)v[0]].keySet()){
                if(visited[(int)key] <= v[1] + graph[(int)v[0]].get(key))
                    continue;

                visited[(int)key] = graph[(int)v[0]].get(key) + v[1];
                q.offer(new long[]{key, graph[(int)v[0]].get(key) + v[1]});
            }

        }

        return visited[target] == Long.MAX_VALUE ? -1 : visited[target];
    }

    static void run(
        int nodeCount,
        int[][] roads,
        int start,
        int target,
        long expected
    ) {
        long actual = solution(
            nodeCount, roads, start, target
        );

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
            0, 3, 4L
        );

        run(
            4,
            new int[][]{
                {0, 1, 3},
                {1, 2, 4}
            },
            0, 3, -1L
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
            0, 4, 9L
        );

        run(
            1,
            new int[][]{},
            0, 0, 0L
        );

        run(
            4,
            new int[][]{
                {0, 1, 1_000_000_000},
                {1, 2, 1_000_000_000},
                {2, 3, 1_000_000_000}
            },
            0, 3, 3_000_000_000L
        );
    }
}
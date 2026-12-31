import java.util.*;

public class 할인권을활용한최소배송비용 {
    static long solution(
        int nodeCount,
        int[][] roads,
        int start,
        int target
    ) {

        // 문제: 할인권을 활용한 최소 배송 비용
        //
        // 물류센터가 nodeCount개 존재합니다.
        // 물류센터 번호는 0번부터 nodeCount - 1번까지입니다.
        //
        // roads[i] = {a, b, cost}는
        // a번 센터에서 b번 센터로 이동할 수 있으며,
        // 이동 비용이 cost라는 의미입니다.
        //
        // 모든 연결은 단방향입니다.
        //
        // 배송 과정에서 사용할 수 있는 할인권이
        // 한 장 주어집니다.
        //
        // 할인권을 사용하면 하나의 회선에 대한
        // 이동 비용을 절반으로 줄일 수 있습니다.
        //
        // 소수점 이하는 버립니다.
        // 예를 들어 이동 비용이 7이라면
        // 할인 후 비용은 3입니다.
        //
        // 할인권은 최대 한 번만 사용할 수 있으며,
        // 반드시 사용할 필요는 없습니다.
        //
        // start에서 target까지 이동하는 데 필요한
        // 최소 비용을 반환하세요.
        //
        // 도착할 수 없다면 -1을 반환합니다.
        // start와 target이 같다면 0을 반환합니다.
        //
        // 예시
        //
        // nodeCount = 4
        // roads = {
        //     {0, 1, 8},
        //     {1, 3, 8},
        //     {0, 2, 3},
        //     {2, 3, 15}
        // }
        //
        // start = 0, target = 3
        //
        // 0 → 1 → 3
        // 할인 적용 비용: 4 + 8 = 12
        //
        // 0 → 2 → 3
        // 할인 적용 비용: 3 + 7 = 10
        //
        // 따라서 최소 비용은 10입니다.
        //
        // 제한 조건
        // - 1 <= nodeCount <= 200,000
        // - 0 <= roads.length <= 300,000
        // - roads[i].length == 3
        // - 0 <= a, b, start, target < nodeCount
        // - a != b
        // - 1 <= cost <= 1,000,000,000
        // - 동일한 두 센터 사이에 여러 회선이 존재할 수 있습니다.
        // - 정답은 int 범위를 넘을 수 있습니다.

        List<Node>[] graph = new ArrayList[nodeCount];

        for(int i = 0; i < nodeCount; i++)
            graph[i] = new ArrayList();

        for(int[] road : roads){
            graph[road[0]].add(new Node(road[1], road[2], 0));
        }

        long[][] count = new long[nodeCount][2];

        for(int i = 0; i < nodeCount; i++){
            count[i][0] = Long.MAX_VALUE;
            count[i][1] = Long.MAX_VALUE;
        }

        PriorityQueue<Node> q = new PriorityQueue<>((x, y) -> Long.compare(x.getCost(), y.getCost()));

        count[start][0] = 0;
        q.add(new Node(start, 0, 0));

        while(!q.isEmpty()){
            Node n = q.poll();

            int node = n.getNode();
            long cost = n.getCost();
            int used = n.getUsed();

            if(cost > count[node][used])
                continue;

            if(node == target)
                return cost;

            for(Node next : graph[node]){
                int nextNode = next.getNode();

                for(int i = 0; i < 2; i++){
                    int nextUsed = used + i;
                    long nextCost = next.getCost();

                    if(nextUsed > 1)
                        break;

                    if(i == 1)
                        nextCost /= 2;

                    if(count[nextNode][nextUsed] > cost + nextCost){
                        count[nextNode][nextUsed] = cost + nextCost;
                        q.add(new Node(nextNode, count[nextNode][nextUsed], nextUsed));
                    }
                }
            }
        }

        return -1;
    }

    static class Node{
        int node;
        long cost;
        int used;

        public Node(int node, long cost, int used){
            this.node = node;
            this.cost = cost;
            this.used = used;
        }

        public int getNode(){
            return node;
        }

        public long getCost(){
            return cost;
        }

        public int getUsed(){
            return used;
        }
    }

    static void run(
        int nodeCount,
        int[][] roads,
        int start,
        int target,
        long expected
    ) {
        long actual = solution(nodeCount, roads, start, target);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            4,
            new int[][]{
                {0, 1, 8},
                {1, 3, 8},
                {0, 2, 3},
                {2, 3, 15}
            },
            0, 3,
            10L
        );

        run(
            3,
            new int[][]{
                {0, 1, 4},
                {1, 2, 100}
            },
            0, 2,
            54L
        );

        run(
            2,
            new int[][]{
                {0, 1, 7}
            },
            0, 1,
            3L
        );

        run(
            3,
            new int[][]{
                {0, 1, 5},
                {2, 1, 2}
            },
            0, 2,
            -1L
        );

        run(
            1,
            new int[][]{},
            0, 0,
            0L
        );

        run(
            2,
            new int[][]{
                {0, 1, 3},
                {0, 1, 10}
            },
            0, 1,
            1L
        );

        run(
            4,
            new int[][]{
                {0, 1, 1_000_000_000},
                {1, 2, 1_000_000_000},
                {2, 3, 1_000_000_000}
            },
            0, 3,
            2_500_000_000L
        );

        run(
            2,
            new int[][]{
                {0, 1, 1}
            },
            0, 1,
            0L
        );
    }
}
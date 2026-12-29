import java.util.*;

public class 전체결제시스템점검완료시간 {
    static long solution(int[] durations, int[][] dependencies) {

        // 문제: 전체결제시스템점검완료시간
        //
        // 결제 시스템의 점검 작업별 소요 시간이
        // durations 배열에 주어집니다.
        //
        // durations[i]는 i번 작업을 완료하는 데
        // 필요한 시간입니다.
        //
        // dependencies[i] = {a, b}는
        // a번 작업이 완료되어야 b번 작업을
        // 시작할 수 있다는 의미입니다.
        //
        // 선행 작업이 여러 개라면 모든 선행 작업이
        // 완료되어야 해당 작업을 시작할 수 있습니다.
        //
        // 선행 조건을 만족한다면 여러 작업을
        // 동시에 진행할 수 있습니다.
        //
        // 모든 작업을 완료하는 데 필요한
        // 최소 시간을 반환하세요.
        //
        // 모든 작업을 완료할 수 없다면 -1을 반환합니다.
        //
        // 예시
        //
        // durations = {3, 2, 4, 5}
        //
        // dependencies = {
        //     {0, 2},
        //     {1, 2},
        //     {2, 3}
        // }
        //
        // 0번 작업: 시각 0 ~ 3
        // 1번 작업: 시각 0 ~ 2
        // 2번 작업: 시각 3 ~ 7
        // 3번 작업: 시각 7 ~ 12
        //
        // 0번과 1번은 동시에 진행할 수 있지만,
        // 2번은 두 작업이 모두 끝나야 시작할 수 있습니다.
        //
        // 따라서 정답은 12입니다.
        //
        // 제한 조건
        // - 1 <= durations.length <= 200,000
        // - 1 <= durations[i] <= 1,000,000,000
        // - 0 <= dependencies.length <= 300,000
        // - dependencies[i].length == 2
        // - 0 <= a, b < durations.length
        // - a != b
        // - 동일한 선행 관계는 중복되지 않습니다.
        // - 순환 관계가 존재할 수 있습니다.
        // - 정답은 int 범위를 넘을 수 있습니다.

        int len = durations.length;
        List<Integer>[] graph = new ArrayList[len];

        // 위상 저장
        long[] count = new long[len];

        // 초기화
        for(int i = 0; i < len; i++)
            graph[i] = new ArrayList<>();

        // 경로 넣기
        for(int[] d : dependencies){
            graph[d[0]].add(d[1]);
            count[d[1]]++;
        }

        // 답
        long answer = 0;
        int idx = 0;

        PriorityQueue<Node> q = new PriorityQueue<>((x, y) -> Long.compare(x.getCost(), y.getCost()));

        // 큐에 초기 값 넣기
        for(int i = 0; i < len; i++){
            if(count[i] == 0){
                q.offer(new Node(i, durations[i]));
            }
        }

        // 큐 돌리기
        while(!q.isEmpty()){
            Node n = q.poll();

            idx++;

            for(int next : graph[n.getNode()]){
                count[next]--;

                if(count[next] == 0){
                    q.offer(new Node(next, n.getCost() + durations[next]));
                }
            }
            
            answer = n.getCost();
        }

        if(idx != len)
            answer = -1;

        return answer;
    }

    static class Node{
        int node;
        long cost;
        
        public Node(int node, long cost){
            this.node = node;
            this.cost = cost;
        }

        public int getNode(){
            return node;
        }

        public long getCost(){
            return cost;
        }
    }

    static void run(
        int[] durations,
        int[][] dependencies,
        long expected
    ) {
        long actual = solution(durations, dependencies);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{3, 2, 4, 5},
            new int[][]{
                {0, 2},
                {1, 2},
                {2, 3}
            },
            12L
        );

        run(
            new int[]{5, 2, 7},
            new int[][]{},
            7L
        );

        run(
            new int[]{2, 10, 3, 4},
            new int[][]{
                {0, 1},
                {0, 2},
                {1, 3},
                {2, 3}
            },
            16L
        );

        run(
            new int[]{1, 2, 3, 4},
            new int[][]{
                {0, 1},
                {1, 0},
                {2, 3}
            },
            -1L
        );

        run(
            new int[]{3, 5, 2, 1},
            new int[][]{
                {3, 1},
                {1, 0},
                {0, 2}
            },
            11L
        );

        run(
            new int[]{
                1_000_000_000,
                1_000_000_000,
                1_000_000_000
            },
            new int[][]{
                {0, 1},
                {1, 2}
            },
            3_000_000_000L
        );

        run(
            new int[]{5},
            new int[][]{},
            5L
        );
    }
}
import java.util.*;

public class 결제시스템점검순서정하기 {
    static int[] solution(int taskCount, int[][] dependencies) {

        // 문제: 결제 시스템 점검 순서 정하기
        //
        // 결제 시스템의 점검 작업이 taskCount개 있습니다.
        // 작업 번호는 0번부터 taskCount - 1번까지입니다.
        //
        // 일부 작업은 다른 작업을 먼저 완료해야
        // 시작할 수 있습니다.
        //
        // dependencies[i] = {a, b}는
        // a번 작업을 완료한 뒤에 b번 작업을
        // 수행해야 한다는 의미입니다.
        //
        // 모든 작업을 수행할 수 있는 순서를
        // 배열로 반환하세요.
        //
        // 다음 조건을 만족해야 합니다.
        //
        // 1. 모든 작업은 정확히 한 번 수행합니다.
        // 2. 선행 작업은 반드시 먼저 완료해야 합니다.
        // 3. 수행 가능한 작업이 여러 개라면
        //    번호가 가장 작은 작업을 먼저 수행합니다.
        // 4. 모든 작업을 수행할 수 없다면
        //    빈 배열을 반환합니다.
        //
        // 예시
        //
        // taskCount = 4
        // dependencies = {
        //     {0, 2},
        //     {1, 2},
        //     {2, 3}
        // }
        //
        // 0번과 1번 작업은 바로 수행할 수 있습니다.
        // 0번과 1번이 모두 완료되면 2번을 수행합니다.
        // 2번이 완료되면 3번을 수행합니다.
        //
        // 따라서 정답은 {0, 1, 2, 3}입니다.
        //
        // 제한 조건
        // - 1 <= taskCount <= 200,000
        // - 0 <= dependencies.length <= 300,000
        // - dependencies[i].length == 2
        // - 0 <= a, b < taskCount
        // - a != b
        // - 동일한 선행 관계는 중복되지 않습니다.
        // - 순환 관계가 존재할 수 있습니다.


        List<Integer>[] graph = new ArrayList[taskCount];

        for(int i = 0; i < taskCount; i++)
            graph[i] = new ArrayList<>();

        int[] count = new int[taskCount];

        for(int[] d : dependencies){
            count[d[1]]++;
            graph[d[0]].add(d[1]);
        }

        PriorityQueue<Integer> q = new PriorityQueue<>((x, y) -> Integer.compare(x, y));

        int[] answer = new int[taskCount];
        int idx = 0;

        for(int i = 0; i < taskCount; i++){
            if(count[i] == 0)
                q.offer(i);
        }

        while(!q.isEmpty()){
            int n = q.poll();

            answer[idx++] = n;

            for(int next : graph[n]){
                count[next]--;

                if(count[next] == 0){
                    q.offer(next);
                }
            }
        }

        if(idx != taskCount)
            return new int[0];

        return answer;
    }

    static void run(
        int taskCount,
        int[][] dependencies,
        int[] expected
    ) {
        int[] actual = solution(taskCount, dependencies);

        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            4,
            new int[][]{
                {0, 2},
                {1, 2},
                {2, 3}
            },
            new int[]{0, 1, 2, 3}
        );

        run(
            4,
            new int[][]{
                {3, 0},
                {3, 1},
                {1, 2}
            },
            new int[]{3, 0, 1, 2}
        );

        run(
            3,
            new int[][]{
                {0, 1},
                {1, 2},
                {2, 0}
            },
            new int[]{}
        );

        run(
            4,
            new int[][]{},
            new int[]{0, 1, 2, 3}
        );

        run(
            5,
            new int[][]{
                {0, 1},
                {1, 2},
                {3, 4}
            },
            new int[]{0, 1, 2, 3, 4}
        );

        run(
            4,
            new int[][]{
                {0, 1},
                {1, 0},
                {2, 3}
            },
            new int[]{}
        );

        run(
            1,
            new int[][]{},
            new int[]{0}
        );
    }
}
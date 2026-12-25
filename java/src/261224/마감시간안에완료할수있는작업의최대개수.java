import java.util.*;

public class 마감시간안에완료할수있는작업의최대개수 {
    static int solution(int[][] tasks) {

        // 문제: 마감 시간 안에 완료할 수 있는 작업의 최대 개수
        //
        // 작업 정보가 tasks에 주어집니다.
        // tasks[i] = {duration, deadline}
        //
        // duration: 작업에 필요한 시간
        // deadline: 작업을 완료해야 하는 시각
        //
        // 작업은 한 번에 하나만 수행할 수 있고,
        // 모든 작업은 시각 0부터 시작할 수 있습니다.
        //
        // 작업을 일부 선택해서 수행할 때,
        // 선택한 모든 작업을 각각의 마감 시간 안에 완료할 수 있도록 하면서
        // 완료할 수 있는 작업의 최대 개수를 반환하세요.
        //
        // 작업 순서는 자유롭게 정할 수 있습니다.
        //
        // 예시
        //
        // tasks = {
        //     {3, 4},
        //     {2, 5},
        //     {1, 3}
        // }
        //
        // {1, 3}을 먼저 수행하면 시각 1
        // {2, 5}를 다음에 수행하면 시각 3
        //
        // 총 2개의 작업을 마감 안에 완료할 수 있습니다.
        // 세 작업을 모두 수행하면 총 시간이 6이 되어
        // 첫 번째 작업의 마감 시간 4를 지킬 수 없습니다.
        //
        // 따라서 정답은 2입니다.
        //
        // 제한 조건
        // - 1 <= tasks.length <= 200,000
        // - tasks[i].length == 2
        // - 1 <= duration <= 1,000,000,000
        // - duration <= deadline <= 1,000,000,000
        // - 모든 작업은 서로 다른 작업으로 취급합니다.

        PriorityQueue<Integer> q  = new PriorityQueue<>(Collections.reverseOrder());

        Arrays.sort(tasks, (x, y) -> {
            if(x[1] != y[1])
                return Integer.compare(x[1], y[1]);
            return Integer.compare(x[0], y[0]);
        });

        long sum = 0;
        
        for(int i = 0; i < tasks.length; i++){
            int deadline = tasks[i][1];
            int duration = tasks[i][0];

            q.add(duration);
            sum += duration;

            if(deadline < sum){
                sum -= q.poll();
            }
        }

        return q.size();
    }

    static void run(int[][] tasks, int expected) {
        int actual = solution(tasks);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{
                {3, 4},
                {2, 5},
                {1, 3}
            },
            2
        );

        run(
            new int[][]{
                {2, 2},
                {1, 2},
                {3, 3}
            },
            1
        );

        run(
            new int[][]{
                {1, 2},
                {2, 5},
                {3, 7},
                {2, 10}
            },
            4
        );

        run(
            new int[][]{
                {5, 5},
                {4, 6},
                {3, 7}
            },
            1
        );

        run(
            new int[][]{
                {1, 1},
                {1, 2},
                {1, 3},
                {1, 4}
            },
            4
        );
    }
}
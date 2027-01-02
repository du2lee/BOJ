import java.util.*;

public class 마감시간안에완료할수있는작업의최대개수 {
    static int solution(int[][] tasks) {

        // 문제: 마감 시간 안에 완료할 수 있는 작업의 최대 개수
        //
        // 작업 정보가 tasks 배열에 주어집니다.
        //
        // tasks[i] = {duration, deadline}
        //
        // duration: 작업에 필요한 시간
        // deadline: 작업을 완료해야 하는 시각
        //
        // 작업은 시각 0부터 시작할 수 있으며,
        // 한 번에 하나의 작업만 수행할 수 있습니다.
        //
        // 각 작업은 최대 한 번만 수행할 수 있고,
        // 작업을 시작하면 완료할 때까지 중단할 수 없습니다.
        //
        // 작업을 수행하는 순서는 자유롭게 정할 수 있습니다.
        //
        // 선택한 모든 작업을 각각의 마감 시간 안에
        // 완료할 수 있도록 할 때,
        // 수행할 수 있는 작업의 최대 개수를 반환하세요.
        //
        // 작업 완료 시각이 마감 시각과 같아도 가능합니다.
        //
        // 예시
        //
        // tasks = {
        //     {3, 4},
        //     {2, 5},
        //     {1, 3}
        // }
        //
        // {1, 3} 작업 수행: 시각 0 ~ 1
        // {2, 5} 작업 수행: 시각 1 ~ 3
        //
        // 총 2개의 작업을 완료할 수 있습니다.
        //
        // 세 작업을 모두 마감 시간 안에
        // 완료하는 것은 불가능합니다.
        //
        // 따라서 정답은 2입니다.
        //
        // 제한 조건
        // - 1 <= tasks.length <= 200,000
        // - tasks[i].length == 2
        // - 1 <= duration <= 1,000,000,000
        // - duration <= deadline <= 1,000,000,000
        // - 동일한 조건의 작업도 서로 다른 작업으로 취급합니다.
        // - tasks는 정렬되어 있지 않을 수 있습니다.

        Arrays.sort(tasks, (x, y) -> Integer.compare(x[1], y[1]));

        long sum = 0;

        PriorityQueue<int[]> q = new PriorityQueue<>((x, y) -> Integer.compare(y[0], x[0]));

        for(int[] task : tasks){
            int time = task[0];
            int end = task[1];

            q.add(new int[]{time, end});
            sum += time;

            if(sum > end){
                int[] remove = q.poll();
                sum -= remove[0];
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
            2
        );

        run(
            new int[][]{
                {4, 4},
                {3, 5},
                {2, 6},
                {1, 7}
            },
            3
        );

        run(
            new int[][]{
                {1, 3},
                {1, 3},
                {1, 3},
                {1, 3}
            },
            3
        );

        run(
            new int[][]{
                {1_000_000_000, 1_000_000_000},
                {1_000_000_000, 1_000_000_000},
                {1_000_000_000, 1_000_000_000}
            },
            1
        );

        run(
            new int[][]{
                {5, 5}
            },
            1
        );
    }
}
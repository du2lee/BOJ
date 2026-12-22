import java.util.*;

public class 최대결제점검작업수 {
    static int solution(int energy, int[][] tasks) {

        // 문제: 최대 결제 점검 작업 수
        //
        // 현재 사용할 수 있는 작업 에너지가 energy로 주어집니다.
        //
        // 각 결제 점검 작업의 조건은 tasks 배열에 담겨 있습니다.
        // tasks[i] = {requiredEnergy, useEnergy} 형태입니다.
        //
        // 작업을 시작하려면 현재 에너지가 requiredEnergy 이상이어야 하고,
        // 작업을 완료하면 useEnergy만큼 에너지가 감소합니다.
        //
        // 각 작업은 최대 한 번만 수행할 수 있으며,
        // 작업을 수행하는 순서는 자유롭게 정할 수 있습니다.
        //
        // 수행할 수 있는 작업의 최대 개수를 반환하세요.
        //
        // 예시
        //
        // energy = 80
        //
        // tasks = {
        //     {80, 20},
        //     {50, 40},
        //     {30, 10}
        // }
        //
        // 다음 순서로 작업할 수 있습니다.
        //
        // 1. {80, 20} 수행
        //    현재 에너지: 80 → 60
        //
        // 2. {30, 10} 수행
        //    현재 에너지: 60 → 50
        //
        // 3. {50, 40} 수행
        //    현재 에너지: 50 → 10
        //
        // 총 3개의 작업을 수행할 수 있으므로 3을 반환합니다.
        //
        // 제한 조건
        // - 0 <= energy <= 1,000
        // - 1 <= tasks.length <= 8
        // - tasks[i].length == 2
        // - 1 <= requiredEnergy <= 1,000
        // - 1 <= useEnergy <= requiredEnergy
        // - 각 작업은 서로 다른 작업으로 취급합니다.
        
        boolean[] visited = new boolean[tasks.length];

        return dfs(tasks, energy, visited, 0);
    }

    static int dfs(int[][] tasks, int energy, boolean[] visited, int count){

        int maxCount = count;

        for(int i = 0; i < tasks.length; i++){
            if(visited[i])
                continue;

            if(energy < tasks[i][0])
                continue;

            visited[i] = true;
            maxCount = Math.max(dfs(tasks, energy - tasks[i][1], visited, count + 1), maxCount);
            visited[i] = false;

        }

        return maxCount;
    }

    static void run(
        int energy,
        int[][] tasks,
        int expected
    ) {
        int actual = solution(energy, tasks);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            80,
            new int[][]{
                {80, 20},
                {50, 40},
                {30, 10}
            },
            3
        );

        run(
            30,
            new int[][]{
                {30, 10},
                {30, 10},
                {20, 20}
            },
            2
        );

        run(
            10,
            new int[][]{
                {20, 5},
                {10, 10}
            },
            1
        );

        run(
            50,
            new int[][]{
                {60, 10},
                {70, 20}
            },
            0
        );

        run(
            100,
            new int[][]{
                {100, 30},
                {70, 20},
                {50, 10},
                {40, 40}
            },
            4
        );

        run(
            20,
            new int[][]{
                {20, 5}
            },
            1
        );
    }
}
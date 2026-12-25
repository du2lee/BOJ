import java.util.*;

public class 최소결제경로비용 {
    static long solution(int[][] costs) {

        // 문제: 최소 결제 경로 비용
        //
        // 결제 단계가 2차원 배열 costs로 주어집니다.
        // costs[i][j]는 i행 j열 단계에 진입할 때 필요한 비용입니다.
        //
        // 시작 위치는 왼쪽 위 [0][0]이고,
        // 도착 위치는 오른쪽 아래 [행-1][열-1]입니다.
        //
        // 한 번에 오른쪽 또는 아래쪽으로만 이동할 수 있습니다.
        // 왼쪽이나 위쪽으로 이동할 수 없습니다.
        //
        // 시작 위치부터 도착 위치까지 이동하면서
        // 지나간 모든 칸의 비용 합이 최소가 되는 경로를 찾고,
        // 그 최소 비용을 반환하세요.
        //
        // 시작 위치의 비용도 합계에 포함합니다.
        //
        // 예시
        //
        // costs = {
        //     {1, 3, 1},
        //     {1, 5, 1},
        //     {4, 2, 1}
        //
        // 최소 경로:
        // 1 → 3 → 1 → 1 → 1
        //
        // 총비용은 7입니다.
        //
        // 제한 조건
        // - 1 <= costs.length <= 1,000
        // - 1 <= costs[i].length <= 1,000
        // - 모든 행의 길이는 같습니다.
        // - 1 <= costs[i][j] <= 1,000,000,000
        // - 결과는 int 범위를 넘을 수 있습니다.

        int lenX = costs.length;
        int lenY = costs[0].length;

        long dp[][] = new long[lenX][lenY];

        for(int i = 0; i < lenX; i++){
            for(int j = 0; j < lenY; j++)
                dp[i][j] = Long.MAX_VALUE;
        }
        
        dp[0][0] = costs[0][0];

        for(int x = 0 ; x < lenX; x++){
            for(int y = 0; y < lenY; y++){
                if(x == 0 && y == 0)
                    continue;

                int cost = costs[x][y];

                if(x == 0) {
                    dp[x][y] = dp[x][y - 1] + cost;
                    continue;
                }

                if(y == 0) {
                    dp[x][y] = dp[x - 1][y] + cost;
                    continue;
                }

                dp[x][y] = Math.min(dp[x - 1][y], dp[x][y - 1]) + cost;
            }
        }

        return dp[lenX - 1][lenY - 1];
    }

    static void run(int[][] costs, long expected) {
        long actual = solution(costs);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{
                {1, 3, 1},
                {1, 5, 1},
                {4, 2, 1}
            },
            7L
        );

        run(
            new int[][]{
                {1, 2},
                {1, 1}
            },
            3L
        );

        run(
            new int[][]{
                {5}
            },
            5L
        );

        run(
            new int[][]{
                {5, 1, 2, 1}
            },
            9L
        );

        run(
            new int[][]{
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
            },
            5L
        );
    }
}
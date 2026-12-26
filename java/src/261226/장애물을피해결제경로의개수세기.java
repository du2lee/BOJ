import java.util.*;

public class 장애물을피해결제경로의개수세기 {
    static long solution(int[][] map) {

        // 문제: 장애물을 피해 결제 경로의 개수 세기
        //
        // 결제 경로가 2차원 배열 map으로 주어집니다.
        //
        // - 0: 이동할 수 있는 칸
        // - 1: 이동할 수 없는 장애물
        //
        // 시작 위치는 왼쪽 위 [0][0]이고,
        // 도착 위치는 오른쪽 아래 [행-1][열-1]입니다.
        //
        // 한 번에 오른쪽 또는 아래쪽으로만 이동할 수 있습니다.
        //
        // 시작 위치에서 도착 위치까지 이동하는 경로의 개수를 반환하세요.
        // 장애물이 있는 칸은 지나갈 수 없습니다.
        //
        // 같은 칸들을 지나더라도 이동 순서가 다르면
        // 서로 다른 경로로 계산합니다.
        //
        // 예시
        //
        // map = {
        //     {0, 0, 0},
        //     {0, 1, 0},
        //     {0, 0, 0}
        // }
        //
        // 가능한 경로는 2개입니다.
        //
        // 제한 조건
        // - 1 <= map.length <= 30
        // - 1 <= map[i].length <= 30
        // - 모든 행의 길이는 같습니다.
        // - map의 원소는 0 또는 1입니다.
        // - 시작 위치와 도착 위치는 항상 0입니다.
        // - 결과는 long 범위 안에 있습니다.
        int lenX = map.length;
        int lenY = map[0].length;

        long[][] dp = new long[lenX][lenY];

        for(int x = 0; x < lenX; x++){
            if(map[x][0] == 1)
                break;
            dp[x][0] = 1;
        }

        for(int y = 0; y < lenY; y++){
            if(map[0][y] == 1)
                break;
            dp[0][y] = 1;
        }
  
        for(int x = 1; x < lenX; x++){
            for(int y = 1; y < lenY; y++){
                if(map[x][y] == 1)
                    continue;

                dp[x][y] = dp[x-1][y] + dp[x][y-1];
            }
        }

        return dp[lenX - 1][lenY - 1];
    }

    static void run(int[][] map, long expected) {
        long actual = solution(map);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
            },
            2L
        );

        run(
            new int[][]{
                {0, 1},
                {0, 0}
            },
            1L
        );

        run(
            new int[][]{
                {0, 0, 0},
                {0, 0, 0}
            },
            3L
        );

        run(
            new int[][]{
                {0}
            },
            1L
        );

        run(
            new int[][]{
                {0, 0, 0},
                {1, 1, 0},
                {0, 0, 0}
            },
            1L
        );
    }
}
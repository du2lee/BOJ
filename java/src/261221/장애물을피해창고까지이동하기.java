import java.util.*;

public class 장애물을피해창고까지이동하기 {
    static int solution(int[][] map) {

        // 문제: 장애물을피해창고까지이동하기
        //
        // 물류센터의 지도가 2차원 배열 map으로 주어집니다.
        //
        // - 0: 이동할 수 있는 칸
        // - 1: 이동할 수 없는 장애물
        //
        // 출발 위치는 왼쪽 위인 [0, 0]이고,
        // 도착 위치는 오른쪽 아래인
        // [map.length - 1, map[0].length - 1]입니다.
        //
        // 한 번에 상하좌우로 인접한 칸 하나만 이동할 수 있습니다.
        // 지도 밖이나 장애물이 있는 칸으로는 이동할 수 없습니다.
        //
        // 출발 위치에서 도착 위치까지 이동하는 데 필요한
        // 최소 이동 횟수를 반환하세요.
        //
        // 도착할 수 없다면 -1을 반환합니다.
        // 출발 위치와 도착 위치가 같은 경우에는 0을 반환합니다.
        //
        // 예시
        //
        // map = {
        //     {0, 0, 1, 0},
        //     {1, 0, 1, 0},
        //     {0, 0, 0, 0},
        //     {0, 1, 1, 0}
        // }
        //
        // 최소 이동 경로 중 하나:
        // [0,0] → [0,1] → [1,1] → [2,1]
        // → [2,2] → [2,3] → [3,3]
        //
        // 따라서 최소 이동 횟수는 6입니다.
        //
        // 제한 조건
        // - 1 <= map.length <= 1,000
        // - 1 <= map[i].length <= 1,000
        // - 모든 행의 길이는 같습니다.
        // - map의 원소는 0 또는 1입니다.
        // - 출발 위치와 도착 위치는 항상 0입니다.
        // - 전체 칸의 개수는 최대 1,000,000개입니다.

        //
        Deque<int[]> q = new ArrayDeque<>();

        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};

        q.add(new int[]{0, 0});
        map[0][0] = 1;

        int answer = 0;

        int lenX = map.length;
        int lenY = map[0].length;

        while(!q.isEmpty()){
            int[] v = q.pollFirst();
            
            for(int i = 0; i < 4; i++){
                int nx = v[0] + dx[i];
                int ny = v[1] + dy[i];

                if(nx < 0 || ny < 0 || nx >= lenX || ny >= lenY)
                    continue;

                if(map[nx][ny] != 0)
                    continue;

                map[nx][ny] = map[v[0]][v[1]] + 1;
                q.add(new int[]{nx, ny});
            }

        } 

        return map[lenX - 1][lenY - 1] - 1;
    }

    static void run(int[][] map, int expected) {
        int actual = solution(map);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{
                {0, 0, 1, 0},
                {1, 0, 1, 0},
                {0, 0, 0, 0},
                {0, 1, 1, 0}
            },
            6
        );

        run(
            new int[][]{
                {0, 1},
                {1, 0}
            },
            -1
        );

        run(
            new int[][]{
                {0}
            },
            0
        );

        run(
            new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
            },
            4
        );

        run(
            new int[][]{
                {0, 0, 0, 1},
                {1, 1, 0, 1},
                {0, 0, 0, 1},
                {0, 1, 1, 0}
            },
            -1
        );
    }
}
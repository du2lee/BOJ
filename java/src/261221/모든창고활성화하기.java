import java.util.*;

public class 모든창고활성화하기 {
    static int solution(int[][] warehouses) {

        // 문제: 모든 창고 활성화하기
        //
        // 물류센터의 창고 상태가 2차원 배열 warehouses로 주어집니다.
        //
        // 각 칸의 의미는 다음과 같습니다.
        //
        // - 1: 이미 활성화된 창고
        // - 0: 아직 활성화되지 않은 창고
        // - -1: 사용할 수 없는 공간
        //
        // 활성화된 창고는 1분이 지날 때마다 상하좌우로 인접한
        // 비활성 창고를 동시에 활성화합니다.
        //
        // 새롭게 활성화된 창고도 다음 1분이 지나면
        // 인접한 비활성 창고를 활성화할 수 있습니다.
        //
        // 모든 비활성 창고가 활성화되는 데 필요한 최소 시간을 반환하세요.
        //
        // 모든 창고가 처음부터 활성화되어 있다면 0을 반환합니다.
        // 활성화할 수 없는 창고가 하나라도 남는다면 -1을 반환합니다.
        //
        // 사용할 수 없는 공간은 활성화할 필요가 없습니다.
        //
        // 예시
        //
        // warehouses = {
        //     {1, 0, 0},
        //     {0, -1, 0},
        //     {0, 0, 0}
        // }
        //
        // 0분:
        // 1  0  0
        // 0 -1  0
        // 0  0  0
        //
        // 1분 후에는 시작점의 오른쪽과 아래쪽 창고가 활성화됩니다.
        // 이와 같은 방식으로 퍼져 나가면 4분 후 모든 창고가
        // 활성화됩니다.
        //
        // 제한 조건
        // - 1 <= warehouses.length <= 1,000
        // - 1 <= warehouses[i].length <= 1,000
        // - 모든 행의 길이는 같습니다.
        // - 각 원소는 -1, 0, 1 중 하나입니다.
        // - 처음부터 활성화된 창고가 하나 이상 존재합니다.
        // - 전체 칸의 개수는 최대 1,000,000개입니다.

        Deque<int[]> q = new ArrayDeque<>();

        int lenX = warehouses.length;
        int lenY = warehouses[0].length;

        int count = 0;
        int answer = 0;

        int[] dx = new int[]{0, 1, 0, -1};
        int[] dy = new int[]{1, 0, -1, 0};
        
        for(int i = 0; i < lenX; i++){
            for(int j = 0; j < lenY; j++){
                if(warehouses[i][j] == 1){
                    q.add(new int[]{i, j, 0});
                    count++;
                }
                else if(warehouses[i][j] == -1)
                    count++;      
            }
        }

        while(!q.isEmpty()){
            int[] v = q.pollFirst();

            answer = Math.max(answer, v[2]);

            for(int i = 0; i < 4; i++){
                int nx = v[0] + dx[i];
                int ny = v[1] + dy[i];
                int value = v[2] + 1;

                if(nx < 0 || ny < 0 || nx >= lenX || ny >= lenY)
                    continue;

                if(warehouses[nx][ny] == 1 || warehouses[nx][ny] == -1)
                    continue;

                warehouses[nx][ny] = 1;
                q.add(new int[]{nx, ny, value});
                count++;
            }
        }

        if(count != lenX * lenY)
            return -1;

        return answer;
    }

    static void run(int[][] warehouses, int expected) {
        int actual = solution(warehouses);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{
                {1, 0, 0},
                {0, -1, 0},
                {0, 0, 0}
            },
            4
        );

        run(
            new int[][]{
                {1, -1, 0},
                {-1, -1, 0},
                {0, 0, 0}
            },
            -1
        );

        run(
            new int[][]{
                {1, 1},
                {1, 1}
            },
            0
        );

        run(
            new int[][]{
                {1, 0, 0},
                {0, 0, 0},
                {0, 0, 1}
            },
            2
        );

        run(
            new int[][]{
                {0, 0, 1, 0, 0}
            },
            2
        );
    }
}
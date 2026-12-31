import java.util.*;

public class 장애물을한번제거하고창고까지이동하기 {
    static int solution(int[][] map) {

        // 문제: 장애물을한번제거하고창고까지이동하기
        //
        // 물류센터의 지도가 2차원 배열 map으로 주어집니다.
        //
        // 0: 이동할 수 있는 칸
        // 1: 이동할 수 없는 장애물
        //
        // 출발 위치는 왼쪽 위 [0][0]이고,
        // 도착 위치는 오른쪽 아래 [행-1][열-1]입니다.
        //
        // 한 번에 상하좌우로 인접한 칸 하나만
        // 이동할 수 있습니다.
        //
        // 단, 이동하는 도중 장애물을 최대 한 번
        // 제거할 수 있습니다.
        //
        // 장애물을 제거하면서 해당 칸으로 이동하는 것도
        // 이동 횟수 1회로 계산합니다.
        //
        // 장애물을 반드시 제거할 필요는 없습니다.
        //
        // 출발 위치에서 도착 위치까지 필요한
        // 최소 이동 횟수를 반환하세요.
        //
        // 도착할 수 없다면 -1을 반환합니다.
        // 출발 위치와 도착 위치가 같다면 0을 반환합니다.
        //
        // 예시
        //
        // map = {
        //     {0, 1, 0},
        //     {0, 1, 0},
        //     {1, 1, 0}
        // }
        //
        // [0][1]의 장애물을 제거하면
        // 다음과 같이 이동할 수 있습니다.
        //
        // [0][0] → [0][1] → [0][2]
        // → [1][2] → [2][2]
        //
        // 따라서 정답은 4입니다.
        //
        // 제한 조건
        // - 1 <= map.length <= 1,000
        // - 1 <= map[i].length <= 1,000
        // - 모든 행의 길이는 같습니다.
        // - map의 원소는 0 또는 1입니다.
        // - 출발 위치와 도착 위치는 항상 0입니다.
        // - 전체 칸의 개수는 최대 1,000,000개입니다.


        //  bfs

        int lenX = map.length;
        int lenY = map[0].length;

        int[] dx = {0, 0, 1, -1};
        int[] dy = {1, -1, 0, 0};

        // 비용
        int[][][] count = new int[lenX][lenY][2];

        for(int x = 0; x < lenX; x++){
            for(int y = 0; y < lenY; y++){
                count[x][y][0] = Integer.MAX_VALUE;
                count[x][y][1] = Integer.MAX_VALUE;
            }
                
        }

        ArrayDeque<Node> q = new ArrayDeque<>();

        count[0][0][0] = 0;
        count[0][0][1] = 0;
        q.offer(new Node(0, 0, 0));

        while(!q.isEmpty()){
            Node n = q.poll();

            if(n.getX() == lenX - 1 && n.getY() == lenY - 1)
                break;

            for(int i = 0; i < dx.length; i++){
                for(int used = 0; used < 2; used++){
                    if(count[n.getX()][n.getY()][used] == Integer.MAX_VALUE)
                        continue;

                    int nx = n.getX() + dx[i];
                    int ny = n.getY() + dy[i];
                    int cost = n.getCost() + 1;

                    if(nx < 0 || ny < 0 || nx >= lenX || ny >= lenY)
                        continue;

                    // 벽인데 이미 사용함
                    if(map[nx][ny] == 1 && used == 1)
                        continue;

                    if(map[nx][ny] == 1 && used == 0)
                        used = 1;
                    
                    if(cost < count[nx][ny][used]){
                        count[nx][ny][used] = cost;
                        q.add(new Node(nx, ny, cost));
                    }   
                }
            }
        }

        int answer = Math.min(count[lenX - 1][lenY - 1][0], count[lenX - 1][lenY - 1][1]);

        if(answer == Integer.MAX_VALUE)
            return -1;

        return answer;
    }

    static class Node{
        int x;
        int y;
        int cost;


        public Node(int x, int y, int cost){
            this.x = x;
            this.y = y;
            this.cost = cost;
        }

        public int getX(){
            return x;
        }

        public int getY(){
            return y;
        }

        public int getCost(){
            return cost;
        }

        public void setX(int x){
            this.x = x;
        }

        public void setY(int y){
            this.y = y;
        }

        public void setCost(int cost){
            this.cost = cost;
        }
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
                {0, 1, 0},
                {0, 1, 0},
                {1, 1, 0}
            },
            4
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
                {0, 1, 1},
                {1, 1, 1},
                {1, 1, 0}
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
                {0, 1, 0, 0}
            },
            3
        );

        run(
            new int[][]{
                {0, 1, 1, 0}
            },
            -1
        );

        run(
            new int[][]{
                {0, 1, 0, 0, 1, 0},
                {0, 0, 0, 1, 1, 0},
                {1, 1, 1, 1, 1, 0}
            },
            9
        );
    }
}
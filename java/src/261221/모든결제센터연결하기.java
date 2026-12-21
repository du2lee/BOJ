import java.util.*;

public class 모든결제센터연결하기 {
    static long solution(int centerCount, int[][] connections) {

        // 문제: 모든 결제 센터 연결하기
        //
        // 결제 센터는 0번부터 centerCount - 1번까지 존재합니다.
        //
        // 두 결제 센터를 연결할 수 있는 회선 정보가
        // connections 배열에 담겨 있습니다.
        //
        // connections[i] = {a, b, cost}는
        // a번 센터와 b번 센터를 양방향으로 연결할 수 있고,
        // 해당 회선을 설치하는 비용이 cost라는 의미입니다.
        //
        // 설치된 회선을 여러 개 거쳐서 연결될 수 있다면
        // 두 센터는 연결된 것으로 봅니다.
        //
        // 모든 결제 센터가 서로 연결되도록 회선을 설치할 때,
        // 필요한 최소 비용을 반환하세요.
        //
        // 모든 센터를 연결할 수 없다면 -1을 반환합니다.
        //
        // 모든 회선을 설치할 필요는 없으며,
        // 같은 센터를 다시 방문하는 순환 연결이 생겨도
        // 연결 여부에는 추가적인 이점이 없습니다.
        //
        // 센터가 하나뿐이라면 회선이 필요하지 않으므로 0을 반환합니다.
        //
        // 예시
        //
        // centerCount = 4
        //
        // connections = {
        //     {0, 1, 1},
        //     {0, 2, 4},
        //     {1, 2, 2},
        //     {1, 3, 5},
        //     {2, 3, 1}
        // }
        //
        // 다음 회선을 선택할 수 있습니다.
        //
        // 0 - 1 : 비용 1
        // 2 - 3 : 비용 1
        // 1 - 2 : 비용 2
        //
        // 모든 센터가 연결되고 총비용은 4입니다.
        //
        // 제한 조건
        // - 1 <= centerCount <= 200,000
        // - 0 <= connections.length <= 300,000
        // - connections[i].length == 3
        // - 0 <= a, b < centerCount
        // - a != b
        // - 1 <= cost <= 1,000,000,000
        // - 동일한 두 센터의 연결 정보는 중복되지 않습니다.
        // - 최소 비용의 합은 int 범위를 넘을 수 있습니다.

        int[] parents = new int[centerCount];
        int[] size = new int[centerCount];

        int count = centerCount;
        long answer = 0;

        for(int i = 0; i < centerCount; i++){
            parents[i] = i;
            size[i] = 1;
        }
        
        Arrays.sort(connections, (x, y) -> Integer.compare(x[2], y[2]));

        for(int i = 0; i < connections.length; i++){
            int[] v = connections[i];

            if(union(parents, size, v[0], v[1])){
                count--;
                answer += v[2];
            }

            if(count == 1)
                break;
        }

        if(count != 1)
            return -1;

        return answer;
    }

    static int find(int[] parents, int x){
        if(parents[x] == x)
            return x;

        parents[x] = find(parents, parents[x]);
        return parents[x];
    }

    static boolean union(int[] parents, int[] size, int x, int y){
        int findX = find(parents, x);
        int findY = find(parents, y);

        if(findX == findY)
            return false;

        if(size[findX] < size[findY]){
            int temp = findX;
            findX = findY;
            findY = temp;
        }

        parents[findY] = findX;
        size[findX] += size[findY];

        return true;
    }

    static void run(
        int centerCount,
        int[][] connections,
        long expected
    ) {
        long actual = solution(centerCount, connections);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            4,
            new int[][]{
                {0, 1, 1},
                {0, 2, 4},
                {1, 2, 2},
                {1, 3, 5},
                {2, 3, 1}
            },
            4L
        );

        run(
            3,
            new int[][]{
                {0, 1, 5}
            },
            -1L
        );

        run(
            1,
            new int[][]{},
            0L
        );

        run(
            5,
            new int[][]{
                {0, 1, 10},
                {0, 2, 3},
                {1, 2, 1},
                {1, 3, 2},
                {2, 3, 8},
                {3, 4, 4},
                {2, 4, 9}
            },
            10L
        );

        run(
            4,
            new int[][]{
                {0, 1, 1_000_000_000},
                {1, 2, 1_000_000_000},
                {2, 3, 1_000_000_000}
            },
            3_000_000_000L
        );
    }
}
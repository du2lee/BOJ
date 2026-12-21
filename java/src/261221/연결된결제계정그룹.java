import java.util.*;

public class 연결된결제계정그룹 {
    static int solution(int accountCount, int[][] links) {

        // 문제: 연결된 결제 계정 그룹
        //
        // 결제 계정은 0번부터 accountCount - 1번까지 존재합니다.
        //
        // 서로 연관된 두 계정의 번호가 배열 links에 담겨 있습니다.
        // links[i] = {a, b}라면 a번 계정과 b번 계정이
        // 직접 연결되어 있다는 뜻입니다.
        //
        // 계정의 연결 관계는 양방향입니다.
        //
        // 두 계정이 직접 연결되어 있지 않더라도 다른 계정을 거쳐
        // 이어질 수 있다면 같은 그룹으로 봅니다.
        //
        // 예를 들어 다음 관계가 있다면:
        //
        // 0 - 1
        //     |
        //     2
        //
        // 0번과 2번은 직접 연결되어 있지 않지만,
        // 1번을 거쳐 연결되므로 같은 그룹입니다.
        //
        // 어떠한 계정과도 연결되지 않은 계정 역시
        // 혼자 하나의 그룹을 구성합니다.
        //
        // 전체 계정이 몇 개의 연결된 그룹으로 나뉘는지 반환하세요.
        //
        // 예시
        //
        // accountCount = 5
        // links = {{0, 1}, {1, 2}, {3, 4}}
        //
        // 그룹 1: {0, 1, 2}
        // 그룹 2: {3, 4}
        //
        // 따라서 2를 반환합니다.
        //
        // 제한 조건
        // - 1 <= accountCount <= 200,000
        // - 0 <= links.length <= 300,000
        // - links[i].length == 2
        // - 0 <= links[i][0], links[i][1] < accountCount
        // - 같은 연결 관계가 중복해서 주어지지 않습니다.
        // - 자기 자신과 연결되는 관계는 주어지지 않습니다.

        int[] parents = new int[accountCount];
        int[] size = new int[accountCount];
        
        for(int i = 0; i < accountCount; i++){
            parents[i] = i;
            size[i] = 1;
        }

        int answer = accountCount;

        for(int i = 0; i < links.length; i++){
            int[] v = links[i];

            if(union(parents, size, v[0], v[1])){
                answer--;
            }
        }

        return answer;
    }

    static int find(int[] parents, int x){
        if(parents[x] == x)
            return x;

        parents[x] = find(parents, parents[x]);
        return parents[x];
    }

    static boolean union(int[] parents, int[] size, int a, int b){
        int rootA = find(parents, a);
        int rootB = find(parents, b);

        if(rootA == rootB)
            return false;

        if(size[rootA] < size[rootB]){
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parents[rootB] = rootA;
        size[rootA] += size[rootB];

        return true;
    }

    static void run(int accountCount, int[][] links, int expected) {
        int actual = solution(accountCount, links);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            5,
            new int[][]{
                {0, 1},
                {1, 2},
                {3, 4}
            },
            2
        );

        run(
            4,
            new int[][]{},
            4
        );

        run(
            6,
            new int[][]{
                {0, 1},
                {1, 2},
                {2, 3},
                {3, 4},
                {4, 5}
            },
            1
        );

        run(
            7,
            new int[][]{
                {0, 1},
                {1, 2},
                {2, 0},
                {3, 4},
                {5, 6}
            },
            3
        );

        run(
            1,
            new int[][]{},
            1
        );
    }
}
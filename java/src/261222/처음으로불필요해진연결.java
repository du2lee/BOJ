import java.util.*;

public class 처음으로불필요해진연결 {
    static int solution(int accountCount, int[][] links) {

        // 문제: 처음으로 불필요해진 연결
        //
        // 계정은 0번부터 accountCount - 1번까지 존재합니다.
        //
        // 두 계정을 연결하는 작업이 links에 순서대로 주어집니다.
        // links[i] = {a, b}는 a번 계정과 b번 계정을
        // 양방향으로 연결한다는 뜻입니다.
        //
        // 두 계정이 다른 계정을 거쳐서 이미 연결되어 있다면,
        // 두 계정을 다시 연결하는 작업은 새로운 연결을 만들지 않습니다.
        //
        // links를 앞에서부터 적용할 때 처음으로 불필요해진
        // 연결 작업의 인덱스를 반환하세요.
        //
        // 인덱스는 0부터 시작합니다.
        // 모든 연결 작업이 필요하다면 -1을 반환하세요.
        //
        // 예시
        //
        // accountCount = 5
        //
        // links = {
        //     {0, 1},
        //     {1, 2},
        //     {3, 4},
        //     {2, 0}
        // }
        //
        // 0번 작업: 0과 1을 연결
        // 1번 작업: 1과 2를 연결
        // 2번 작업: 3과 4를 연결
        //
        // 이 시점에 0과 2는 1을 거쳐 이미 연결되어 있습니다.
        // 따라서 {2, 0}은 처음으로 불필요해진 연결이고
        // 해당 작업의 인덱스인 3을 반환합니다.
        //
        // 제한 조건
        // - 1 <= accountCount <= 200,000
        // - 0 <= links.length <= 300,000
        // - links[i].length == 2
        // - 0 <= links[i][0], links[i][1] < accountCount
        // - links[i][0] != links[i][1]
        // - 동일한 연결 작업이 중복해서 주어지지는 않습니다.


        int[] parent = new int[accountCount];
        int[] size = new int[accountCount];

        for(int i = 0; i < accountCount; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(int i = 0; i < links.length; i++){
            int[] v = links[i];

            if(!union(parent, size, v[0], v[1]))
                return i;
        }

        return -1;
    }

    static int find(int[] parent, int x){
        if(parent[x] == x)
            return x;

        parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    static boolean union(int[] parent, int[] size, int a, int b){
        int findA = find(parent, a);
        int findB = find(parent, b);

        if(findA == findB)
            return false;

        if(size[findA] < size[findB]){
            int temp = findA;
            findA = findB;
            findB = temp;
        }

        parent[findB] = findA;
        size[findA] += size[findB];

        return true;
    }

    static void run(
        int accountCount,
        int[][] links,
        int expected
    ) {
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
                {3, 4},
                {2, 0}
            },
            3
        );

        run(
            4,
            new int[][]{
                {0, 1},
                {1, 2},
                {2, 3}
            },
            -1
        );

        run(
            3,
            new int[][]{
                {0, 1},
                {1, 2},
                {0, 2}
            },
            2
        );

        run(
            6,
            new int[][]{
                {0, 1},
                {2, 3},
                {1, 2},
                {4, 5},
                {3, 5},
                {0, 5}
            },
            5
        );

        run(
            1,
            new int[][]{},
            -1
        );
    }
}
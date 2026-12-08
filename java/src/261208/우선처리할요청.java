import java.util.*;

public class 우선처리할요청 {
    static int[] solution(int[][] operations) {
        // 정수로 표현한 요청의 우선순위를 관리하려고 해. 숫자가 작을수록 먼저 처리해야 해.

        // 작업 목록 operations를 앞에서부터 처리한 뒤, 요청을 처리한 결과를 배열로 반환해.
        // - {1, priority}: 우선순위가 priority인 요청을 추가해.
        // - {2, 0}: 대기 중인 요청 중 우선순위 숫자가 가장 작은 요청을 꺼내 결과에 추가해.
        // - 처리할 요청이 없다면 결과에 -1을 추가해.
        // - 같은 우선순위의 요청은 여러 개 들어올 수 있어.
        // 제한 조건
        // - 1 ≤ operations.length ≤ 200,000
        // - 추가할 요청의 우선순위는 1 이상 1,000,000 이하야.
        // - 각 작업은 {1, priority} 또는 {2, 0} 형태야.
        // - 처리 작업이 하나도 없다면 빈 배열을 반환해.


        PriorityQueue<Integer> queue = new PriorityQueue<>();

        List<Integer> answer = new ArrayList<>();

        for(int i = 0; i < operations.length; i++){

            int command = operations[i][0];
            int value = operations[i][1];

            if(command == 1)
                queue.offer(value);

            if(command == 2){
                if(queue.isEmpty())
                    answer.add(-1);
                else answer.add(queue.poll());
            }
        }
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }

    static void run(int[][] operations, int[] expected) {
        int[] actual = solution(operations);

        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{
                {1, 7},
                {1, 3},
                {1, 3},
                {2, 0},
                {1, 5},
                {2, 0},
                {2, 0},
                {2, 0},
                {2, 0}
            },
            new int[]{3, 3, 5, 7, -1}
        );

        run(
            new int[][]{
                {2, 0},
                {1, 10},
                {2, 0}
            },
            new int[]{-1, 10}
        );

        run(
            new int[][]{
                {1, 4},
                {1, 2}
            },
            new int[]{}
        );
    }
}
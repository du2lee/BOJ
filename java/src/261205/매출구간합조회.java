import java.util.*;

public class 매출구간합조회 {
    static long[] solution(int[] sales, int[][] queries) {
        

        // 일별 매출 배열 sales와 구간 배열 queries가 주어집니다. 각 구간 [left, right]에 대해 sales[left]부터 sales[right]까지의 합을 순서대로 반환하세요. 인덱스는 0부터 시작하며 양 끝 인덱스를 모두 포함합니다.

        // 제약 조건
        // - 1 ≤ sales.length ≤ 200,000
        // - 0 ≤ sales[i] ≤ 1,000,000,000
        // - 1 ≤ queries.length ≤ 200,000
        // - 각 구간은 0 ≤ left ≤ right < sales.length를 만족합니다.

        List<Long> sumList = new ArrayList<>();

        // sale 길이
        int saleLen = sales.length;

        // 쿼리 길이
        int queryLen = queries.length;

        // 정답
        List<Long> answer = new ArrayList<>();
        
        sumList.add((long)sales[0]);

        // 처음부터 해당 길이 까지의 합계 계산
        for(int i = 1; i < saleLen ; i++){
            sumList.add(sumList.get(i - 1) + sales[i]);
        }

        // 정답 계산 : 오른쪽 까지 합 - 왼쪽 까지 합
        for(int i = 0; i < queryLen; i ++){
            long value = sumList.get(queries[i][1]) - sumList.get(queries[i][0]) + sales[queries[i][0]];
            answer.add(value);
        }

        return answer.stream().mapToLong(Long::longValue).toArray();
    }

    static void run(int[] sales, int[][] queries, long[] expected) {
        long[] actual = solution(sales, queries);
        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{2, 3, 5, 7, 11},
            new int[][]{{0, 2}, {1, 3}, {4, 4}},
            new long[]{10, 15, 11}
        );

        run(
            new int[]{1_000_000_000, 1_000_000_000, 500_000_000},
            new int[][]{{0, 2}, {1, 1}},
            new long[]{2_500_000_000L, 1_000_000_000L}
        );
    }
}
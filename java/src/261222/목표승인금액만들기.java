import java.util.*;

public class 목표승인금액만들기 {
    static long solution(int[] numbers, int target) {

        // 문제: 목표 승인 금액 만들기
        //
        // 정수 배열 numbers가 주어집니다.
        //
        // 각 숫자의 앞에 반드시 + 또는 - 중 하나를 붙여
        // 모든 숫자를 사용해야 합니다.
        //
        // 이렇게 만든 전체 계산 결과가 target과 같아지는
        // 방법의 수를 반환하세요.
        //
        // 숫자의 위치가 다르면 값이 같더라도 서로 다른 숫자로 봅니다.
        //
        // 예시
        //
        // numbers = {1, 1, 1, 1, 1}
        // target = 3
        //
        // 다음과 같은 방법들이 있습니다.
        //
        // -1 +1 +1 +1 +1 = 3
        // +1 -1 +1 +1 +1 = 3
        // +1 +1 -1 +1 +1 = 3
        // +1 +1 +1 -1 +1 = 3
        // +1 +1 +1 +1 -1 = 3
        //
        // 따라서 5를 반환합니다.
        //
        // 제한 조건
        // - 1 <= numbers.length <= 20
        // - 1 <= numbers[i] <= 50
        // - -1,000 <= target <= 1,000
        // - 결과는 long 범위 안에 있습니다.

        return dfs(numbers, target, 0, 0);
    }

    static long dfs(int[] numbers, int target, int idx, int sum){
        if(numbers.length == idx)
            return sum == target ? 1L : 0L;

        // +
        long plus = dfs(numbers, target, idx + 1, sum + numbers[idx]);

        // -
        long minus = dfs(numbers, target, idx + 1, sum - numbers[idx]);

        return plus + minus;
    }

    static void run(int[] numbers, int target, long expected) {
        long actual = solution(numbers, target);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{1, 1, 1, 1, 1},
            3,
            5L
        );

        run(
            new int[]{4, 1, 2, 1},
            4,
            2L
        );

        run(
            new int[]{1},
            1,
            1L
        );

        run(
            new int[]{1},
            -1,
            1L
        );

        run(
            new int[]{2, 3},
            0,
            0L
        );

        run(
            new int[]{10, 20, 30},
            0,
            2L
        );
    }
}
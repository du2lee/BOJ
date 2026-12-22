import java.util.*;

public class 목표결제금액을만드는조합 {
    static long solution(int[] amounts, int target) {

        // 문제: 목표 결제 금액을 만드는 조합
        //
        // 사용할 수 있는 할인 금액이 배열 amounts에 담겨 있습니다.
        //
        // 각 할인 항목은 한 번만 선택할 수 있습니다.
        // 할인 항목을 일부 선택했을 때 선택한 금액의 합이
        // target과 정확히 같아지는 조합의 개수를 반환하세요.
        //
        // 선택하는 순서만 다른 경우는 같은 조합으로 봅니다.
        //
        // 예를 들어 amounts = {1, 2, 3, 4}, target = 5라면:
        //
        // - 1과 4를 선택
        // - 2와 3을 선택
        //
        // 총 2가지이므로 2를 반환합니다.
        //
        // 배열에서 위치가 다른 항목은 금액이 같더라도
        // 서로 다른 할인 항목으로 취급합니다.
        //
        // 예를 들어 amounts = {2, 2, 2}, target = 4라면
        // 세 항목 중 두 항목을 고르는 방법은 3가지이므로
        // 결과는 3입니다.
        //
        // 제한 조건
        // - 1 <= amounts.length <= 20
        // - 1 <= amounts[i] <= 10,000
        // - 1 <= target <= 200,000
        // - 결과는 long 범위 안에 있습니다.

        return dfs(amounts, target, 0, 0);
    }

    static long dfs(int[] amounts, int target, int index, int sum){

        if(sum > target)
            return 0;

        if(index == amounts.length)
            return sum == target ? 1L : 0L;

        // 선택 X

        long nonSelected = dfs(amounts, target, index + 1, sum);

        // 선택 ㅇㅇ
        long selected = dfs(amounts, target, index + 1, sum + amounts[index]);

        return nonSelected + selected;

    }

    static void run(int[] amounts, int target, long expected) {
        long actual = solution(amounts, target);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{1, 2, 3, 4},
            5,
            2L
        );

        run(
            new int[]{2, 2, 2},
            4,
            3L
        );

        run(
            new int[]{5},
            5,
            1L
        );

        run(
            new int[]{5},
            3,
            0L
        );

        run(
            new int[]{1, 1, 1, 1},
            2,
            6L
        );

        run(
            new int[]{3, 7, 2, 9, 4},
            9,
            2L
        );
    }
}
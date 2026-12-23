import java.util.*;

public class 조건을만족하는결제인증번호 {
    static long solution(
        int[] digits,
        int length,
        int divisor
    ) {

        // 문제: 조건을 만족하는 결제 인증번호 — 재풀이
        //
        // 서로 다른 숫자가 담긴 배열 digits에서 숫자를 골라
        // 정확히 length자리의 인증번호를 만드세요.
        //
        // - 하나의 숫자는 최대 한 번만 사용할 수 있습니다.
        // - 숫자를 배치하는 순서가 다르면 다른 인증번호입니다.
        // - 첫 번째 숫자는 0일 수 없습니다.
        // - divisor로 나누어떨어지는 인증번호의 개수를 반환합니다.
        //
        // 예시
        //
        // digits = {1, 2, 3}
        // length = 2
        // divisor = 3
        //
        // 만들 수 있는 인증번호 중 3의 배수:
        //
        // 12, 21
        //
        // 따라서 2를 반환합니다.
        //
        // 추가 구현 조건
        // - String을 사용하지 마세요.
        // - StringBuilder를 사용하지 마세요.
        // - Integer.parseInt를 사용하지 마세요.
        //
        // 제한 조건
        // - 1 <= digits.length <= 9
        // - digits의 원소는 0 이상 9 이하입니다.
        // - digits에는 중복된 숫자가 없습니다.
        // - 1 <= length <= digits.length
        // - 1 <= divisor <= 1,000

        boolean[] visited = new boolean[digits.length];

        return dfs(digits, length, divisor, visited, 0, 0);
    }

    static long dfs(int[] digits, int length, int divisor, boolean[] visited, int depth, long sum){

        if(depth == length)
            return sum % divisor == 0 ? 1L : 0L;

        long count = 0;

        for(int i = 0; i < digits.length; i++){
            if(visited[i])
                continue;

            if(depth == 0 && digits[i] == 0)
                continue;

            visited[i] = true;
            count += dfs(digits, length, divisor, visited, depth + 1, sum * 10 + digits[i]);
            visited[i] = false;
        }

        return count;


    }

    static void run(
        int[] digits,
        int length,
        int divisor,
        long expected
    ) {
        long actual = solution(digits, length, divisor);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{1, 2, 3},
            2,
            3,
            2L
        );

        run(
            new int[]{0, 1, 2},
            2,
            2,
            3L
        );

        run(
            new int[]{1, 2, 3, 4},
            3,
            3,
            12L
        );

        run(
            new int[]{0, 5},
            2,
            5,
            1L
        );

        run(
            new int[]{9, 0, 3},
            2,
            3,
            4L
        );

        run(
            new int[]{1, 2},
            2,
            7,
            1L
        );
    }
}
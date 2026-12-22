import java.util.*;

public class 조건을만족하는결제인증번호 {
    static long solution(
        int[] digits,
        int length,
        int divisor
    ) {

        // 문제: 조건을 만족하는 결제 인증번호
        //
        // 서로 다른 숫자가 담긴 배열 digits가 주어집니다.
        //
        // digits에서 숫자를 골라 정확히 length자리의 인증번호를
        // 만들려고 합니다.
        //
        // 하나의 숫자는 인증번호에서 최대 한 번만 사용할 수 있으며,
        // 숫자를 배치하는 순서가 다르면 서로 다른 인증번호입니다.
        //
        // 인증번호의 첫 번째 숫자는 0일 수 없습니다.
        //
        // 완성된 인증번호가 divisor로 나누어떨어지는 경우의 수를
        // 반환하세요.
        //
        // 예시
        //
        // digits = {1, 2, 3}
        // length = 2
        // divisor = 3
        //
        // 만들 수 있는 두 자리 인증번호:
        //
        // 12, 13, 21, 23, 31, 32
        //
        // 이 중 3으로 나누어떨어지는 인증번호:
        //
        // 12, 21
        //
        // 따라서 2를 반환합니다.
        //
        // 제한 조건
        // - 1 <= digits.length <= 9
        // - digits의 원소는 0 이상 9 이하입니다.
        // - digits에는 중복된 숫자가 없습니다.
        // - 1 <= length <= digits.length
        // - 1 <= divisor <= 1,000
        // - 결과는 long 범위 안에 있습니다.

        boolean[] visited = new boolean[digits.length];
        StringBuilder s = new StringBuilder();
        return dfs(digits, length, divisor, visited, s);
    }

    static long dfs(int[] digits, int length, int divisor, boolean[] visited, StringBuilder s){

        if(s.length() == length){
            int value = Integer.parseInt(s.toString());
            return value % divisor == 0 ? 1L : 0L;
        }

        long count = 0;

        for(int i = 0; i < digits.length; i++){
            if(visited[i])
                continue;

            if(s.length() == 0 && digits[i] == 0)
                continue;

            visited[i] = true;
            s.append(digits[i]);
            count += dfs(digits, length, divisor, visited,s);
            s.deleteCharAt(s.length() - 1);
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
            1,
            2,
            2L
        );

        run(
            new int[]{5},
            1,
            5,
            1L
        );

        run(
            new int[]{0, 5},
            2,
            5,
            1L
        );

        run(
            new int[]{1, 2},
            2,
            7,
            1L
        );
    }
}
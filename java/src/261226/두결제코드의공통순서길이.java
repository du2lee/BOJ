import java.util.*;

public class 두결제코드의공통순서길이 {
    static int solution(String first, String second) {

        // 문제: 두 결제 코드의 공통 순서 길이
        //
        // 두 문자열 first와 second가 주어집니다.
        //
        // 각 문자열에서 일부 문자를 삭제해서
        // 두 문자열에 공통으로 포함되는 문자열을 만들 수 있습니다.
        //
        // 단, 문자의 순서는 유지해야 합니다.
        // 연속해서 붙어 있을 필요는 없습니다.
        //
        // 만들 수 있는 공통 문자열 중 가장 긴 길이를 반환하세요.
        //
        // 예시
        //
        // first = "ABCBDAB"
        // second = "BDCAB"
        //
        // 공통으로 만들 수 있는 문자열:
        // "BCAB", "BDAB" 등
        //
        // 가장 긴 길이는 4입니다.
        //
        // 주의:
        // "공통 부분 문자열"이 아니라
        // 문자의 순서만 유지하면 되는 "공통 부분 수열"입니다.
        //
        // 예시
        //
        // first = "ABC"
        // second = "AC"
        //
        // "AC"를 만들 수 있으므로 결과는 2입니다.
        //
        // 제한 조건
        // - 1 <= first.length() <= 1,000
        // - 1 <= second.length() <= 1,000
        // - first와 second는 영문 대문자로만 이루어져 있습니다.

        int[][] dp = new int[first.length() + 1][second.length() + 1];

        for(int x = 1; x < first.length() + 1; x++){
            for(int y = 1; y < second.length() + 1; y++){
                if(first.charAt(x - 1) == second.charAt(y - 1))
                    dp[x][y] = dp[x - 1][y - 1] + 1;
                else
                    dp[x][y] = Math.max(dp[x - 1][y], dp[x][y - 1]);
            }
        }

        return dp[first.length()][second.length()];
    }

    static void run(String first, String second, int expected) {
        int actual = solution(first, second);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            "ABCBDAB",
            "BDCAB",
            4
        );

        run(
            "PAYMENT",
            "PAY",
            3
        );

        run(
            "ABC",
            "DEF",
            0
        );

        run(
            "ABCD",
            "ACD",
            3
        );

        run(
            "AAB",
            "ABA",
            2
        );
    }
}
import java.util.*;

public class 가장긴문자열길이 {
    static int solution(String first, String second) {

        // 문제
        // 두 문자열에서 일부 문자를 삭제해
        // 두 문자열에 공통으로 포함되는 가장 긴 문자열의 길이를 반환하세요.
        //
        // 문자를 삭제해도 남은 문자의 순서는 유지해야 합니다.
        // 문자가 원래 붙어 있을 필요는 없습니다.
        //
        // 예시
        // first = "ABCBDAB"
        // second = "BDCAB"
        //
        // 가장 긴 공통 문자열의 길이는 4입니다.
        //
        // 제한 조건
        // - 1 <= first.length() <= 1,000
        // - 1 <= second.length() <= 1,000
        // - 영문 대문자만 사용됩니다.

        int[][] answer = new int[first.length() + 1][second.length() + 1];

        for(int x = 1; x < first.length() + 1; x++){
            for(int y = 1; y < second.length() + 1; y++){
                if(first.charAt(x - 1) == second.charAt(y - 1))
                    answer[x][y] = answer[x - 1][y - 1] + 1;
                else
                    answer[x][y] = Math.max(answer[x - 1][y], answer[x][y - 1]);
            }
        }

        return answer[first.length()][second.length()];
    }

    static void run(String first, String second, int expected) {
        int actual = solution(first, second);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run("ABCBDAB", "BDCAB", 4);
        run("PAYMENT", "PAY", 3);
        run("ABC", "DEF", 0);
        run("ABCD", "ACD", 3);
        run("AAB", "ABA", 2);
    }
}
import java.util.*;

public class 조건을만족하는수열중가장긴길이 {
    static int solution(int[] benefits) {

        // 문제
        // 결제 혜택 수치가 순서대로 benefits 배열에 주어집니다.
        //
        // 배열에서 일부 값을 골라 수열을 만들 수 있습니다.
        // 선택한 값들의 원래 순서는 유지해야 합니다.
        // 선택한 값은 앞에서 뒤로 갈수록 반드시 커져야 합니다.
        // 연속해서 붙어 있을 필요는 없습니다.
        //
        // 조건을 만족하는 수열 중 가장 긴 길이를 반환하세요.
        //
        // 예시
        // benefits = {10, 20, 10, 30, 20, 50}
        //
        // 가장 긴 수열 중 하나:
        // 10 → 20 → 30 → 50
        //
        // 따라서 정답은 4입니다.
        //
        // 제한 조건
        // - 1 <= benefits.length <= 2,000
        // - 1 <= benefits[i] <= 1,000,000,000
        // - 같은 값은 증가하는 것으로 보지 않습니다.

        int len = benefits.length;
        int[] dp = new int[len];
        Arrays.fill(dp, 1);

        int answer = 1;

        for(int i = 0; i < len; i++){
            int cache = 1;

            for(int j = i - 1; j > -1; j--){
                if(benefits[i] > benefits[j])
                    cache = Math.max(cache, dp[j] + 1);
            }

            dp[i] = cache;
            answer = Math.max(answer, dp[i]);
        }

        return answer;
    }

    static void run(int[] benefits, int expected) {
        int actual = solution(benefits);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(new int[]{10, 20, 10, 30, 20, 50}, 4);
        run(new int[]{3, 2, 1}, 1);
        run(new int[]{1, 2, 3, 4}, 4);
        run(new int[]{5, 1, 6, 2, 3, 4}, 4);
        run(new int[]{7}, 1);
    }
}
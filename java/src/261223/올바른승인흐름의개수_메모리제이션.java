import java.util.*;

public class 올바른승인흐름의개수_메모리제이션 {
    static long solution(int pairCount) {

        // 문제: 올바른 승인 흐름의 개수
        //
        // 승인 시작을 여는 괄호 '('로,
        // 승인 종료를 닫는 괄호 ')'로 표현합니다.
        //
        // 여는 괄호와 닫는 괄호를 각각 pairCount개 사용해
        // 올바른 괄호 문자열을 만들려고 합니다.
        //
        // 올바른 괄호 문자열은 다음 조건을 모두 만족합니다.
        //
        // 1. 여는 괄호와 닫는 괄호의 개수가 같습니다.
        // 2. 문자열의 어느 위치까지 확인하더라도
        //    닫는 괄호의 개수가 여는 괄호보다 많을 수 없습니다.
        //
        // 만들 수 있는 올바른 괄호 문자열의 개수를 반환하세요.
        //
        // 예시
        //
        // pairCount = 3
        //
        // 만들 수 있는 올바른 괄호 문자열:
        //
        // ((()))
        // (()())
        // (())()
        // ()(())
        // ()()()
        //
        // 따라서 5를 반환합니다.
        //
        // 제한 조건
        // - 1 <= pairCount <= 12
        // - 결과는 long 범위 안에 있습니다.
        //
        // 문자열을 실제로 저장하거나 반환할 필요는 없습니다.
        // 올바른 문자열의 개수만 반환하면 됩니다.

        long[][] memo = new long[pairCount + 1][pairCount + 1];

        return dfs(pairCount, 0, 0, memo);
    }

    static long dfs(int pairCount, int left, int right, long[][] memo){
        if(left == pairCount && right == pairCount){
            return 1;
        }
            
        long count = 0;
        // 왼쪽 괄호 넣기
        if(left < pairCount){
            if(memo[left + 1][right] == 0)
                memo[left + 1][right] += dfs(pairCount, left + 1, right, memo);
            count += memo[left + 1][right];
        }
        
        // 오른쪽 괄호 넣기
        if(right < pairCount && left > right){
            if(memo[left][right + 1] == 0)
                memo[left][right + 1] += dfs(pairCount, left, right + 1, memo);
            count += memo[left][right + 1];
        }

        return count;

    }

    static void run(int pairCount, long expected) {
        long actual = solution(pairCount);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(1, 1L);
        run(2, 2L);
        run(3, 5L);
        run(4, 14L);
        run(5, 42L);
        run(6, 132L);
    }
}
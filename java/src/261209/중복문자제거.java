import java.util.*;

public class 중복문자제거 {
    static String solution(String s) {
        // 영문 소문자로 이루어진 문자열 s가 주어져. 문자열에서 서로 붙어 있는 같은 문자 두 개를 제거해.

        // 문자를 제거한 뒤에도 같은 문자 두 개가 붙어 있다면, 더 이상 제거할 수 없을 때까지 계속 반복해. 최종적으로 남은 문자열을 반환해.

        // 예를 들어 s = "abbaca"라면:
        // 1. "bb"를 제거하면 "aaca"
        // 2. 이어서 "aa"를 제거하면 "ca"
        // 따라서 "ca"를 반환해.

        // 모든 문자가 제거되면 빈 문자열 ""을 반환해.

        // 제한 조건
        // - 1 ≤ s.length() ≤ 200,000
        // - s는 영문 소문자 a~`z`로만 이루어져 있어.

        // 이건 스택으로 풀면 됨

        Deque<Character> q = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++){
            char value = s.charAt(i);

            if(q.size() > 0 && q.peekLast() == value){
                q.pollLast();
                continue;
            }       

            q.addLast(value);
        }

        StringBuilder answer = new StringBuilder();

        for(char c : q){
            answer.append(c);
        }

        return answer.toString();
    }

    static void run(String s, String expected) {
        String actual = solution(s);

        System.out.println(
            "결과: \"" + actual + "\" / 기대값: \"" + expected + "\""
        );
    }

    public static void main(String[] args) {
        run("abbaca", "ca");
        run("azxxzy", "ay");
        run("aaaa", "");
        run("abc", "abc");
        run("a", "a");
    }
}
import java.util.*;

public class 처음으로한번만등장한문자 {
    static int solution(String s) {
        // 문자열 s에서 전체 문자열을 기준으로 정확히 한 번만 등장한 문자 중, 가장 앞에 있는 문자의 인덱스를 반환하세요.

        // 그런 문자가 없다면 -1을 반환합니다. 인덱스는 0부터 시작합니다.
        // 제한 조건
        // - 1 ≤ s.length() ≤ 200,000
        // - s는 영문 소문자 a~`z`로만 이루어져 있습니다.

        // 문자열길이
        int len = s.length();

        // 정답
        int answer = Integer.MAX_VALUE;

        // 해시맵으로 처음 나왔는지 여부 확인
        Map<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < len ; i++){
            char key = s.charAt(i);

            if(map.containsKey(key))
                map.put(key, -1);
            else
                map.put(key, i);
        }

        for(char key : map.keySet()){
            int value = map.get(key);
            if(value != -1 && answer > value)
                answer = value;
        }

        if(answer == Integer.MAX_VALUE)
            answer = -1;

        return answer;

    }

    static void run(String s, int expected) {
        int actual = solution(s);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run("aabbcdde", 4);
        run("aabb", -1);
        run("z", 0);
        run("abacb", 3);
    }
}
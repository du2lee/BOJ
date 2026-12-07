import java.util.*;

public class 회원순위정렬 {
    static String[] solution(String[] names, int[] scores) {
        // 회원의 이름이 담긴 배열 names와 점수가 담긴 배열 scores가 주어집니다. 같은 인덱스의 이름과 점수는 같은 회원의 정보입니다.

        // 다음 기준에 따라 회원을 정렬하고, 정렬된 이름 배열을 반환하세요.
        // 1. 점수가 높은 회원이 먼저 옵니다.
        // 2. 점수가 같다면 이름이 사전 순으로 앞선 회원이 먼저 옵니다.
        // 제한 조건
        // - 1 ≤ names.length ≤ 200,000
        // - scores.length == names.length
        // - 이름은 영문 소문자로 이루어져 있으며 길이는 1~20입니다.
        // - 회원 이름은 서로 중복되지 않습니다.
        // - 0 ≤ scores[i] ≤ 1,000,000,000

        Map<String, Integer> map = new HashMap<>();

        // 길이
        int len = names.length;

        for(int i = 0; i < len; i++){
            map.put(names[i], scores[i]);
        }

        // 정렬

        List<Map.Entry<String, Integer>> answer = new ArrayList<>(map.entrySet());

        answer.sort((a,b) -> {
            int compare = Integer.compare(b.getValue(), a.getValue());
            if(compare != 0)
                return compare;

            return a.getKey().compareTo(b.getKey());
        });


        return new String[0];
    }

    static void run(String[] names, int[] scores, String[] expected) {
        String[] actual = solution(names, scores);

        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new String[]{"mike", "amy", "zoe", "bob"},
            new int[]{80, 95, 80, 95},
            new String[]{"amy", "bob", "mike", "zoe"}
        );

        run(
            new String[]{"tom", "ann"},
            new int[]{70, 90},
            new String[]{"ann", "tom"}
        );

        run(
            new String[]{"lee"},
            new int[]{100},
            new String[]{"lee"}
        );
    }
}
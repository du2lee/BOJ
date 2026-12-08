import java.util.*;

public class 상품종류가제한된연속구간 {
    static int solution(String s, int k) {
        // s에서 서로 다른 상품 종류가 최대 k개인 연속 구간을 찾아, 그중 가장 긴 구간의 길이를 반환해.
        // 1 ≤ s.length() ≤ 200,000
        // s는 영문 소문자 a~z로만 이루어져 있어.
        // 1 ≤ k ≤ 26

        int left = 0;
        int right = 0;

        int matched = 0;

        int answerLeft = -1;
        int answerRight = -1;

        Map<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            right = i;

            char c = s.charAt(right);
            
            // 처음 인입
            if(!map.containsKey(c)){
                matched += 1;
                map.put(c, 0);
            }

            // 횟수 추가
            map.put(c, map.get(c) + 1);

            while(matched > k && left < right){
                char cl = s.charAt(left);

                map.put(cl, map.get(cl) - 1);

                left += 1;

                if(map.get(cl) == 0){
                    matched -= 1;
                    map.remove(cl);
                }

                if(matched == k)
                    break;
            }

            // 체크 후 긴거 저장
            if(matched <= k){
                if(answerRight - answerLeft < right - left){
                    answerRight = right;
                    answerLeft = left;
                }
            }
        } 

        return answerRight - answerLeft + 1;
    }

    static void run(String s, int k, int expected) {
        int actual = solution(s, k);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run("abaccc", 2, 4);
        run("eceba", 2, 3);
        run("aaaa", 1, 4);
        run("abc", 5, 3);
        run("abac", 1, 1);
    }
}
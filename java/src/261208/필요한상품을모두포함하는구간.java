import java.util.*;

public class 필요한상품을모두포함하는구간 {
    static int[] solution(String[] products, String[] required) {

        // 고객이 살펴본 상품 코드가 순서대로 담긴 배열 products와, 반드시 포함해야 하는 상품 코드가 담긴 배열 required가 주어져.

        // products에서 required의 모든 상품 코드를 하나 이상 포함하는 연속 구간 중 길이가 가장 짧은 구간을 찾아 [시작 인덱스, 끝 인덱스]로 반환해.
        // - 인덱스는 0부터 시작하고, 구간에는 양 끝이 모두 포함돼.
        // - 가장 짧은 구간이 여러 개라면 시작 인덱스가 가장 작은 구간을 반환해.
        // - 조건을 만족하는 구간이 없다면 [-1, -1]을 반환해.
        // - required에 없는 상품이 구간에 포함되어도 괜찮아.

        // 제한 조건
        // - 1 ≤ products.length ≤ 200,000
        // - 1 ≤ required.length ≤ 50,000
        // - 각 상품 코드는 영문 대문자로 이루어진 길이 1~10의 문자열이야.
        // - required 안에 중복된 코드는 없어.

        int left = 0;
        int right = 0;

        int matched = 0;

        int answerLeft = -1;
        int answerRight = 200001;

        Map<String, Integer> map = new HashMap<>();

        // 필수 값 초기화
        for(int i = 0; i < required.length; i++)
            map.put(required[i], 0);

        for(int i = 0; i < products.length; i++){
            right = i;
            String value = products[right];

            if(!map.containsKey(value))
                continue;

            // 갯수 더하기
            map.put(value, map.get(value) + 1);

            if(map.get(value) == 1)
                matched += 1;

            // 필수 값이 모두 1개 이상이라면?
            while(left < right){
                String v = products[left];

                if(!map.containsKey(v)){
                    left += 1;
                    continue;
                }

                // 1보다 작은 건 필수 값이 없다는 거임
                if(map.get(v) - 1 < 1)
                    break;
                    
                map.put(v, map.get(v) - 1);
                left += 1;
            }

            if(matched == required.length){
                if(answerRight - answerLeft > right - left){
                    answerRight = right;
                    answerLeft = left;
                }
            }

        }

        int[] answer = {answerLeft, answerRight};

        if(matched != required.length)
            answer[1] = -1;

        return answer;
    }

    static void run(String[] products, String[] required, int[] expected) {
        int[] actual = solution(products, required);

        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new String[]{"A", "B", "A", "C", "B", "C"},
            new String[]{"A", "B", "C"},
            new int[]{1, 3}
        );

        run(
            new String[]{"X", "A", "X", "B", "A"},
            new String[]{"A", "B"},
            new int[]{3, 4}
        );

        run(
            new String[]{"A", "B", "A"},
            new String[]{"A", "C"},
            new int[]{-1, -1}
        );

        run(
            new String[]{"PAY"},
            new String[]{"PAY"},
            new int[]{0, 0}
        );
    }
}
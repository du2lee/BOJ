import java.util.*;

public class 다음으로높은가격 {
    static int[] solution(int[] prices) {

        // 상품의 시간순 가격이 배열 prices로 주어져. 각 시점에 대해 현재 가격보다 높은 가격이 처음으로 나타나는 시점의 인덱스를 구해 배열로 반환해.
        // 1 ≤ prices.length ≤ 200,000
        // 1 ≤ prices[i] ≤ 1,000,000,000

        int[] answer = new int[prices.length];

        Deque<Integer> indexs = new ArrayDeque<>();
        Deque<Integer> value = new ArrayDeque<>();

        for(int i = 0; i < answer.length; i++)
            answer[i] = -1;

        for(int i = 0; i < prices.length; i++){
            int v = prices[i];
            while(indexs.size() > 0){
                int last = value.pollLast();
                if(last >= v){
                    value.addLast(last);
                    break;
                }

                int index = indexs.pollLast();
                answer[index] = i;
            }
            indexs.addLast(i);
            value.addLast(v);
        }

        return answer;
    }

    static void run(int[] prices, int[] expected) {
        int[] actual = solution(prices);

        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{5, 3, 4, 4, 6},
            new int[]{4, 2, 4, 4, -1}
        );

        run(
            new int[]{3, 3, 3},
            new int[]{-1, -1, -1}
        );

        run(
            new int[]{1, 2, 3},
            new int[]{1, 2, -1}
        );

        run(
            new int[]{9},
            new int[]{-1}
        );
    }
}
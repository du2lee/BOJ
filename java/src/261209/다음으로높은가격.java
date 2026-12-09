import java.util.*;

public class 다음으로높은가격 {
    static int[] solution(int[] prices) {
        // 가격이 시간순으로 담긴 배열 prices가 주어져. 각 시점에 대해 현재 가격보다 높은 가격이 처음으로 나타나는 시점의 인덱스를 배열로 반환해.
        
        // - 인덱스는 0부터 시작해.
        // - 현재 시점보다 뒤의 가격만 확인해.
        // - 같은 가격은 높은 가격으로 보지 않아.
        // - 뒤에 더 높은 가격이 없다면 -1을 담아.
        // 제한 조건
        // - 1 ≤ prices.length ≤ 200,000
        // - 1 ≤ prices[i] ≤ 1,000,000,000

        Deque<Integer> q = new ArrayDeque<>();
        Deque<Integer> v = new ArrayDeque<>();
        
        int[] answer = new int[prices.length];

        for(int i = 0; i < prices.length; i++)
            answer[i] = -1;

        for(int i = 0; i < prices.length; i++){
            int value = prices[i];

            while(q.size() > 0){
                if(v.peekLast() >= value)
                    break;

                v.pollLast();
                answer[q.pollLast()] = i;
            }

            v.addLast(value);
            q.addLast(i);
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
import java.util.*;

public class 최근K건의최대결제금액 {
    static int[] solution(int[] amounts, int k) {

        // 문제: 최근K건의최대결제금액
        //
        // 결제 금액이 발생한 순서대로
        // 배열 amounts에 담겨 있습니다.
        //
        // 연속된 k건의 결제를 하나의 구간으로 봅니다.
        //
        // 첫 번째 구간부터 마지막 구간까지
        // 한 칸씩 오른쪽으로 이동하면서
        // 각 구간에 포함된 최대 결제 금액을
        // 순서대로 배열에 담아 반환하세요.
        //
        // 취소 또는 환불 금액은 음수로 표시됩니다.
        //
        // 예시
        //
        // amounts = {1, 3, -1, -3, 5, 3, 6, 7}
        // k = 3
        //
        // 구간              최댓값
        // [1, 3, -1]          3
        // [3, -1, -3]         3
        // [-1, -3, 5]         5
        // [-3, 5, 3]          5
        // [5, 3, 6]           6
        // [3, 6, 7]           7
        //
        // 따라서 정답은 {3, 3, 5, 5, 6, 7}입니다.
        //
        // 제한 조건
        // - 1 <= amounts.length <= 200,000
        // - 1 <= k <= amounts.length
        // - -1,000,000,000 <= amounts[i] <= 1,000,000,000
        // - 동일한 결제 금액이 여러 번 등장할 수 있습니다.
        // - 반환 배열의 길이는 amounts.length - k + 1입니다.

        int left = 0;
        int right = k - 1;
        int[] answer = new int[amounts.length - k + 1];

        Deque<Integer> q = new ArrayDeque<>();
        q.add(0);

        // 초기화
        for(int i = 1; i < k; i++){
            while(!q.isEmpty()){
                if(amounts[q.peekLast()] >= amounts[i])
                    break;
                q.pollLast();
            }
            q.add(i);
        }

        for(int i = 0; i < amounts.length - k; i++){
            answer[i] = amounts[q.peekFirst()];

            if(left == q.peekFirst())
                q.pollFirst();

            left += 1;
            right += 1;

            while(!q.isEmpty()){
                if(amounts[q.peekLast()] >= amounts[right])
                    break;
                q.pollLast();
            }
            q.add(right);
        }

        answer[answer.length - 1] = amounts[q.peekFirst()];

        return answer;
    }

    static void run(
        int[] amounts,
        int k,
        int[] expected
    ) {
        int[] actual = solution(amounts, k);

        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{1, 3, -1, -3, 5, 3, 6, 7},
            3,
            new int[]{3, 3, 5, 5, 6, 7}
        );

        run(
            new int[]{5, 4, 3, 2, 1},
            2,
            new int[]{5, 4, 3, 2}
        );

        run(
            new int[]{1, 2, 3, 4, 5},
            3,
            new int[]{3, 4, 5}
        );

        run(
            new int[]{4, 4, 4, 4},
            2,
            new int[]{4, 4, 4}
        );

        run(
            new int[]{-5, -2, -8, -1},
            2,
            new int[]{-2, -2, -1}
        );

        run(
            new int[]{3, 1, 5},
            1,
            new int[]{3, 1, 5}
        );

        run(
            new int[]{3, 1, 5},
            3,
            new int[]{5}
        );

        run(
            new int[]{9, 1, 2, 3},
            3,
            new int[]{9, 3}
        );

        run(
            new int[]{7},
            1,
            new int[]{7}
        );
    }
}
import java.util.*;

public class 연속된상품번호 {
    static int solution(int[] numbers) {
        // 상품 번호가 담긴 정수 배열 numbers가 주어져. 배열에 존재하는 번호 중 1씩 증가하는 연속된 번호의 최대 개수를 반환해.
        // - 배열에 같은 번호가 여러 번 있어도 하나의 번호로 취급해.
        // - 배열에서 번호가 나열된 순서는 상관없어.
        // 예를 들어 numbers = [100, 4, 200, 1, 3, 2]라면 1, 2, 3, 4가 연속되어 있으므로 4를 반환해.

        // 제한 조건
        //  1 ≤ numbers.length ≤ 200,000
        // -1,000,000,000 ≤ numbers[i] ≤ 1,000,000,000

        Arrays.sort(numbers);

        int count = 1;
        int preValue = numbers[0];
        int answer = 0;

        for(int i = 1; i < numbers.length; i++){
            int value = numbers[i];

            if(value - preValue == 1)
                count += 1;
            else if(value - preValue == 0)
                continue;
            else {
                answer = Math.max(answer, count);
                count = 1;
            }
            preValue = value;
        }

        // 잔여 처리
        answer = Math.max(answer, count);

        return answer;
    }

    static void run(int[] numbers, int expected) {
        int actual = solution(numbers);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(new int[]{100, 4, 200, 1, 3, 2}, 4);
        run(new int[]{-2, -1, -1, 0}, 3);
        run(new int[]{1, 3, 5}, 1);
        run(new int[]{7}, 1);
        run(new int[]{5, 4, 3, 2, 1}, 5);
    }
}
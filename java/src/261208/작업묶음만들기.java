import java.util.*;

public class 작업묶음만들기 {
    static long solution(int[] sizes) {
        // 여러 작업 묶음의 크기가 정수 배열 sizes로 주어져. 다음 규칙을 묶음이 하나만 남을 때까지 반복해.
        // 1. 크기가 가장 작은 묶음 두 개를 꺼내.
        // 2. 두 크기를 더한 값을 새로운 묶음으로 만들어 다시 넣어.
        // 3. 두 묶음을 합칠 때마다, 합친 크기만큼 비용이 발생해.
        // 모든 묶음을 하나로 만들 때 발생한 총비용을 반환해. 처음부터 묶음이 하나라면 합칠 필요가 없으므로 비용은 0이야.

        // 예를 들어 sizes = [1, 2, 3, 4]라면:
        // - 1 + 2 = 3 → 비용 3, 남은 묶음 [3, 3, 4]
        // - 3 + 3 = 6 → 비용 6, 남은 묶음 [4, 6]
        // - 4 + 6 = 10 → 비용 10
        // 따라서 총비용은 3 + 6 + 10 = 19야.

        // 제한 조건
        // - 1 ≤ sizes.length ≤ 100,000
        // - 0 ≤ sizes[i] ≤ 1,000,000
        // - 총비용은 int 범위를 넘을 수 있으므로 long으로 반환해.

        PriorityQueue<Long> q = new PriorityQueue<>();

        long answer = 0;

        for(int i = 0; i < sizes.length; i++)
            q.offer((long)sizes[i]);

        while(q.size() > 1){
            long sum = q.poll() + q.poll();
            answer += sum;
            q.offer(sum);
        }

        return answer;
    }

    static void run(int[] sizes, long expected) {
        long actual = solution(sizes);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(new int[]{1, 2, 3, 4}, 19L);
        run(new int[]{10, 20, 30}, 90L);
        run(new int[]{5}, 0L);
        run(new int[]{0, 0, 1}, 1L);
        run(
            new int[]{1_000_000, 1_000_000, 1_000_000, 1_000_000},
            8_000_000L
        );
    }
}
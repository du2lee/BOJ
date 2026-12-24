import java.util.*;

public class 최대결제점검일정선택 {
    static int solution(int[][] schedules) {

        // 문제: 최대 결제 점검 일정 선택
        //
        // 결제 시스템 점검 일정이 schedules에 주어집니다.
        // schedules[i] = {start, end}는
        // start 시각부터 end 시각까지 점검한다는 뜻입니다.
        //
        // 한 번에 하나의 점검만 진행할 수 있습니다.
        // 한 점검이 끝나는 시각에 다른 점검을 바로 시작할 수 있습니다.
        //
        // 선택한 일정들이 서로 겹치지 않도록 하면서
        // 진행할 수 있는 점검의 최대 개수를 반환하세요.
        //
        // 예를 들어:
        //
        // schedules = {
        //     {1, 3},
        //     {2, 4},
        //     {3, 5},
        //     {0, 7}
        // }
        //
        // {1, 3} → {3, 5}를 선택하면
        // 점검 2개를 진행할 수 있습니다.
        //
        // 따라서 정답은 2입니다.
        //
        // 제한 조건
        // - 1 <= schedules.length <= 200,000
        // - schedules[i].length == 2
        // - 0 <= start < end <= 1,000,000,000
        // - 모든 일정은 서로 다른 일정으로 취급합니다.
        //
        // schedules의 입력 순서는 정렬되어 있지 않을 수 있습니다.

        Arrays.sort(schedules, (x, y) -> {
            if(x[1] != y[1])
                return Integer.compare(x[1], y[1]);

            return Integer.compare(x[0], y[0]);
        });

        int answer = 0;

        int end = 0;

        for(int i = 0; i < schedules.length; i++){
            if(end > schedules[i][0])
                continue;

            answer += 1;
            end = schedules[i][1];
        }

        return answer;
    }

    static void run(int[][] schedules, int expected) {
        int actual = solution(schedules);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[][]{
                {1, 3},
                {2, 4},
                {3, 5},
                {0, 7}
            },
            2
        );

        run(
            new int[][]{
                {1, 2},
                {2, 3},
                {3, 4}
            },
            3
        );

        run(
            new int[][]{
                {0, 10},
                {1, 2},
                {2, 3},
                {3, 4}
            },
            3
        );

        run(
            new int[][]{
                {5, 8},
                {1, 3},
                {3, 5},
                {8, 10}
            },
            4
        );

        run(
            new int[][]{
                {0, 1_000_000_000}
            },
            1
        );
    }
}
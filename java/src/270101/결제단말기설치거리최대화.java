import java.util.*;

public class 결제단말기설치거리최대화 {
    static long solution(int[] positions, int deviceCount) {

        // 문제: 결제 단말기 설치 거리 최대화
        //
        // 결제 단말기를 설치할 수 있는 위치가
        // 정수 배열 positions에 주어집니다.
        //
        // positions에서 서로 다른 위치를 골라
        // deviceCount개의 단말기를 설치하려고 합니다.
        //
        // 하나의 위치에는 단말기를 한 개만
        // 설치할 수 있습니다.
        //
        // 설치된 단말기 사이의 거리 중
        // 가장 가까운 두 단말기의 거리를
        // 최대한 크게 만들려고 합니다.
        //
        // 가능한 가장 가까운 두 단말기 사이의
        // 거리의 최댓값을 반환하세요.
        //
        // 예시
        //
        // positions = {1, 2, 8, 4, 9}
        // deviceCount = 3
        //
        // 위치 1, 4, 8에 설치하면:
        //
        // 1과 4의 거리: 3
        // 4와 8의 거리: 4
        //
        // 가장 가까운 단말기 사이의 거리는 3입니다.
        //
        // 어떤 위치를 선택하더라도
        // 최소 거리를 4 이상으로 만들 수 없습니다.
        //
        // 따라서 정답은 3입니다.
        //
        // 제한 조건
        // - 2 <= positions.length <= 200,000
        // - -2,000,000,000 <= positions[i] <= 2,000,000,000
        // - 2 <= deviceCount <= positions.length
        // - positions에는 중복된 위치가 없습니다.
        // - positions는 정렬되어 있지 않을 수 있습니다.
        // - 정답은 int 범위를 넘을 수 있습니다.

        Arrays.sort(positions);

        int len = positions.length;
        long left = positions[0];
        long right = (long) positions[len - 1] - left;

        long answer = 0;

        while(left <= right){
            //  간격 이상으로 설치 가능 여부 확인
            long mid = (left + right) / 2;

            int count = 1;
            int prev = 0;

            for(int i = 1; i < len; i++){
                if((long)positions[i] - positions[prev] >= mid){
                    count++;
                    prev = i;
                }
            }

            if(count >= deviceCount){
                left = mid + 1;
                answer = Math.max(answer, mid);
            } else
                right = mid - 1;
        }

        return answer;
    }

    static void run(
        int[] positions,
        int deviceCount,
        long expected
    ) {
        long actual = solution(positions, deviceCount);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{1, 2, 8, 4, 9},
            3,
            3L
        );

        run(
            new int[]{0, 10, 20, 30},
            2,
            30L
        );

        run(
            new int[]{0, 10, 20, 30},
            4,
            10L
        );

        run(
            new int[]{1, 2, 3, 100},
            3,
            2L
        );

        run(
            new int[]{-10, -5, 0, 5, 10},
            3,
            10L
        );

        run(
            new int[]{-2_000_000_000, 2_000_000_000},
            2,
            4_000_000_000L
        );

        run(
            new int[]{1, 4, 7, 10, 13},
            4,
            3L
        );

        run(
            new int[]{1, 2},
            2,
            1L
        );
    }
}
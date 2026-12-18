import java.util.*;

public class 최소서버처리속도 {
    static long solution(int[] requests, long hours) {

        // 문제: 최소 서버 처리 속도
        //
        // 처리해야 할 요청 묶음의 크기가 배열 requests에 담겨 있습니다.
        // 서버의 처리 속도를 speed라고 할 때, 서버는 한 시간 동안
        // 하나의 요청 묶음에서 최대 speed개의 요청을 처리할 수 있습니다.
        //
        // 한 시간에는 요청 묶음 하나만 선택할 수 있습니다.
        // 하나의 요청 묶음을 처리하는 데 여러 시간이 걸릴 수 있지만,
        // 남은 처리량을 다른 요청 묶음과 같은 시간에 처리할 수는 없습니다.
        //
        // 예를 들어 처리 속도가 4이고 요청 묶음의 크기가 6이라면
        // 해당 요청 묶음을 모두 처리하는 데 2시간이 필요합니다.
        //
        // 모든 요청을 hours시간 이내에 처리할 수 있는
        // 최소 처리 속도를 반환하세요.
        //
        // 예시
        // requests = [3, 6, 7, 11], hours = 8
        //
        // 처리 속도가 4라면:
        // 3개 묶음  -> 1시간
        // 6개 묶음  -> 2시간
        // 7개 묶음  -> 2시간
        // 11개 묶음 -> 3시간
        //
        // 총 8시간이므로 모든 요청을 처리할 수 있습니다.
        // 처리 속도가 3이라면 총 10시간이 필요하므로 불가능합니다.
        // 따라서 최소 처리 속도는 4입니다.
        //
        // 제한 조건
        // - 1 <= requests.length <= 100,000
        // - 1 <= requests[i] <= 1,000,000,000
        // - requests.length <= hours <= 100,000,000,000,000
        // - 정답은 1 이상입니다.

        // 이분 탐색으로 푼다

        long left = 1;
        long right = 0;

        int len = requests.length;

        // 왼쪽은 1
        // 오른쪽은 requests의 최댓값
        for(int i = 0; i < len; i++){
            right = Math.max(right, requests[i]);
        }

        // 이분탐색 while문
        while(left < right){
            long mid = left + (right - left) / 2;
            long time = 0;

            for(int i = 0; i < len; i++){
                long request = requests[i];

                time += request / mid;

                if(request % mid > 0)
                    time += 1;
            }

            if(hours < time)
                left = mid + 1;
            else{
                right = mid;
            }

        }

        return left;
    }

    static void run(int[] requests, long hours, long expected) {
        long actual = solution(requests, hours);

        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{3, 6, 7, 11},
            8L,
            4L
        );

        run(
            new int[]{30, 11, 23, 4, 20},
            5L,
            30L
        );

        run(
            new int[]{30, 11, 23, 4, 20},
            6L,
            23L
        );

        run(
            new int[]{5},
            5L,
            1L
        );

        run(
            new int[]{1_000_000_000, 1_000_000_000},
            2L,
            1_000_000_000L
        );
    }
}
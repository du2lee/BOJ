import java.util.*;

public class 기능개발 {
    static int[] solution(int[] progresses, int[] speeds) {
        // 기능 수 100개 이하
        // 진도 100 미만
        // 작업 속도 100 이하

        List<Integer> works = new ArrayList<>();

        // 길이
        int len = progresses.length;

        // 앞 작업의 최대 시간
        int maxDays = 0;

        // 작업갯수 카운팅
        int count = 0;

        for(int i = 0; i < len; i++){

            // 현재 작업 완료 시간 계산
            int days = (100 - progresses[i]) / speeds[i];

            if((100 - progresses[i]) % speeds[i] != 0)
                days += 1;

            // 앞 작업 완료 시간과 현재 작업 완료 시간 중 더 긴 시간을 정답으로 설정
            if(maxDays >= days)
                count += 1;
            else {
                works.add(count);
                maxDays = days;
                count = 1;
            }
        }

        works.add(count);

        return works.stream().skip(1).mapToInt(Integer::intValue).toArray();
    }

    static void run(int[] progresses, int[] speeds, int[] expected) {
        int[] actual = solution(progresses, speeds);
        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new int[]{93, 30, 55},
            new int[]{1, 30, 5},
            new int[]{2, 1}
        );

        run(
            new int[]{95, 90, 99, 99, 80, 99},
            new int[]{1, 1, 1, 1, 1, 1},
            new int[]{1, 3, 2}
        );

        run(
            new int[]{99},
            new int[]{1},
            new int[]{1}
        );
    }
}
import java.util.*;

public class 결제수단사용순위 {
    static class PaymentRank {
        String code;
        int count;

        PaymentRank(String code, int count) {
            this.code = code;
            this.count = count;
        }

        String getCode(){
            return code;
        }

        int getCount(){
            return count;
        }
    }

    static String[] solution(String[] codes, int[] counts) {
        // 결제 수단 코드와 사용 횟수가 배열로 주어져. 사용 횟수 내림차순, 횟수가 같으면 코드 오름차순으로 정렬한 코드 배열을 반환해.

        List<PaymentRank> ranks = new ArrayList<>();

        // 길이
        int len = codes.length;

        for(int i = 0; i < len; i++){
            ranks.add(new PaymentRank(codes[i], counts[i]));
        }

        // 정렬
        ranks.sort((a, b) -> {
            int compare = Integer.compare(b.getCount(), a.getCount());
            if(compare != 0)
                return compare;
            return a.getCode().compareTo(b.getCode());
        });

        String[] answer = new String[len];

        for(int i = 0; i < len; i++){
            answer[i] = ranks.get(i).getCode();
        }

        return answer;
    }

    static void run(String[] codes, int[] counts, String[] expected) {
        String[] actual = solution(codes, counts);
        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new String[]{"TOSS", "KAKAO", "NAVER", "PAYCO"},
            new int[]{31, 45, 45, 20},
            new String[]{"KAKAO", "NAVER", "TOSS", "PAYCO"}
        );
    }
}
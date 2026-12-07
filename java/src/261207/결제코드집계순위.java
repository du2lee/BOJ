import java.util.*;

public class 결제코드집계순위 {
    static String[] solution(Map<String, Integer> counts) {
        // 결제 코드별 발생 횟수가 담긴 Map을 받아, 횟수 내림차순, 횟수가 같으면 코드 이름 오름차순으로 정렬한 코드 배열을 반환해 봐.
        
        List<Map.Entry<String, Integer>> codes = new ArrayList<>(counts.entrySet());
        List<String> answer = new ArrayList<>();

        codes.sort((a, b) -> {
            int compare = Integer.compare(b.getValue(), a.getValue());
            if(compare != 0)
                return compare;
            return a.getKey().compareTo(b.getKey());
        });

        for(int i = 0 ; i < codes.size(); i++){
            answer.add(codes.get(i).getKey());
        }

        return answer.toArray(new String[0]);
    }

    static void run(Map<String, Integer> counts, String[] expected) {
        String[] actual = solution(counts);
        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        Map<String, Integer> counts = new HashMap<>();
        counts.put("REFUND", 3);
        counts.put("PAY", 5);
        counts.put("CANCEL", 5);
        counts.put("POINT", 2);

        run(
            counts,
            new String[]{"CANCEL", "PAY", "REFUND", "POINT"}
        );
    }
}
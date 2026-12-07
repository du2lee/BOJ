import java.util.*;

public class 점수순이름정렬 {
    static List<String> solution(Map<String, Integer> scores) {
        // 이름별 점수가 담긴 Map을 받아서 점수 내림차순, 점수가 같으면 이름 오름차순으로 정렬된 이름 목록을 반환해 봐.

        List<Map.Entry<String, Integer>> members = new ArrayList<>(scores.entrySet());

        List<String> answer = new ArrayList<>();

        members.sort((a,b) -> {
            int compare = Integer.compare(b.getValue(), a.getValue());
            if(compare != 0)
                return compare;

            return a.getKey().compareTo(b.getKey());

        });

        for(Map.Entry<String, Integer> member : members){
            answer.add(member.getKey());
        }

        return answer;
    }

    static void run(Map<String, Integer> scores, List<String> expected) {
        List<String> actual = solution(scores);
        System.out.println("결과: " + actual + " / 기대값: " + expected);
    }

    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Mina", 90);
        scores.put("Jisu", 80);
        scores.put("Ara", 90);
        scores.put("Dae", 80);

        run(scores, Arrays.asList("Ara", "Mina", "Dae", "Jisu"));
    }
}
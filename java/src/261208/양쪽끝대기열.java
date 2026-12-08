import java.util.*;

public class 양쪽끝대기열 {
    static String[] solution(String[][] operations) {

        // ADD_FRONT: 맨 앞에 요청 추가
        // ADD_BACK: 맨 뒤에 요청 추가
        // REMOVE_FRONT: 맨 앞 요청 제거 후 결과에 추가
        // REMOVE_BACK: 맨 뒤 요청 제거 후 결과에 추가
        // 비어 있을 때 제거하면 "NONE" 추가

        Deque<String> queue = new ArrayDeque<>();
        List<String> answer = new ArrayList<>();

        for(String[] o : operations){
            String command = o[0];
            String value = o[1];

            if(command.equals("ADD_FRONT"))
                queue.addFirst(value);

            if(command.equals("ADD_BACK"))
                queue.addLast(value);

            if(command.equals("REMOVE_FRONT")){
                if(queue.size() == 0)
                    answer.add("NONE");
                else answer.add(queue.pollFirst());
            }
                
            if(command.equals("REMOVE_BACK")){
                if(queue.size() == 0)
                    answer.add("NONE");
                else answer.add(queue.pollLast());
            }
        }
        
        return answer.toArray(new String[0]);
    }

    static void run(String[][] operations, String[] expected) {
        String[] actual = solution(operations);
        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new String[][]{
                {"ADD_BACK", "P-01"},
                {"ADD_BACK", "P-02"},
                {"ADD_FRONT", "P-00"},
                {"REMOVE_BACK", ""},
                {"REMOVE_FRONT", ""},
                {"REMOVE_FRONT", ""},
                {"REMOVE_FRONT", ""}
            },
            new String[]{"P-02", "P-00", "P-01", "NONE"}
        );
    }
}
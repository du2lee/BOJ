import java.util.*;

public class 결제요청대기열 {

    static String[] solution(String[][] operations) {
        // 작업 목록을 순서대로 처리해 결과를 반환해 봐.
        // - {"ADD", 요청ID}: 요청을 대기열 맨 뒤에 추가
        // - {"PROCESS", ""}: 가장 먼저 들어온 요청을 꺼내 결과에 추가
        // - 처리할 요청이 없으면 결과에 "NONE" 추가
        // - 결과는 PROCESS 작업을 수행한 순서대로 반환

        Queue<String> queue = new ArrayDeque<>();
        List<String> answer = new ArrayList<>();

        int len = operations.length;

        for(int i = 0 ; i < len ; i++){
            String command = operations[i][0];
            String value = operations[i][1];

            if(command.equals("ADD"))
                queue.add(value);

            if(command.equals("PROCESS")){
                if(queue.size() == 0)
                    answer.add("NONE");
                else {
                    String v = queue.poll();
                    answer.add(v);
                }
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
                {"ADD", "P-01"},
                {"ADD", "P-02"},
                {"PROCESS", ""},
                {"ADD", "P-03"},
                {"PROCESS", ""},
                {"PROCESS", ""},
                {"PROCESS", ""}
            },
            new String[]{"P-01", "P-02", "P-03", "NONE"}
        );
    }
}
import java.util.*;

public class 가장자주나온코드 {
    static String solution(String[] codes) {
    
        Arrays.sort(codes); // 오른차순으로 정렬하면서 알파벳 순서 조건에 맞게 변경
        int maxValue = 0;
        String answer = "";

        int cacheValue = 0;
        String cacheStr = "";

        for(String code : codes){

            if(!cacheStr.equals(code)){
                cacheValue = 0;
                cacheStr = code;
            }

            cacheValue += 1;

            if(maxValue < cacheValue){
                maxValue = cacheValue;
                answer = code;
            }

        }

        return answer;
    }

    static void run(String[] codes, String expected) {
        String actual = solution(codes);
        System.out.println("결과: " + actual + " / 기대값: " + expected);
    }

    public static void main(String[] args) {
        run(new String[]{"PAY", "REFUND", "PAY", "CANCEL"}, "PAY");
        run(new String[]{"B", "A", "B", "A"}, "A");
        run(new String[]{"X"}, "X");
    }
}
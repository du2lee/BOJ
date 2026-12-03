import java.util.*;

public class 배열내같은거찾기 {
    static String solution(String[] ids) {

        HashSet<String> seen = new HashSet<>();

        for(String word : ids){
            if(seen.contains(word))
                return word;
            seen.add(word);
        }

        return "NONE";
    }

    static void run(String[] ids, String expected) {
        String actual = solution(ids);
        System.out.println("결과: " + actual + " / 기대값: " + expected);
    }

    public static void main(String[] args) {
        run(new String[]{"A1", "B7", "A1", "C2", "B7"}, "A1");
        run(new String[]{"A1", "B7", "C2"}, "NONE");
        run(new String[]{"X", "X"}, "X");
        run(new String[]{"ONLY"}, "NONE");
    }
}
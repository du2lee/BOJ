import java.util.*;

public class 올바른괄호문자열 {
    static boolean solution(String s) {
        // (는 여는 괄호, )는 닫는 괄호. 모든 여는 괄호가 뒤따르는 닫는 괄호와 짝을 이루면 올바른 문자열
        // 조건은 s가 (와 )로만 이루어져 있고 길이는 1~200,000

        Deque<String> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            if(c == '(')
                stack.addLast("(");

            if(c == ')'){
                if(stack.size() == 0)
                    return false;
                else
                    stack.pollLast();
            }
        }

        if(stack.size() == 0)
            return true;

        return false;
    }

    static void run(String s, boolean expected) {
        boolean actual = solution(s);
        System.out.println(
            "결과: " + actual + " / 기대값: " + expected
        );
    }

    public static void main(String[] args) {
        run("(()())", true);
        run("(())()", true);
        run("(()", false);
        run(")(", false);
        run("()()", true);
    }
}
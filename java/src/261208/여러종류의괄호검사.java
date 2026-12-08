import java.util.*;

public class 여러종류의괄호검사 {
    static boolean solution(String s) {

        // 문자열 s가 올바른 괄호 문자열이면 true, 그렇지 않으면 false를 반환해.

        // 괄호의 종류는 (), [], {} 세 가지야. 모든 괄호는 같은 종류끼리 짝을 이뤄야 하고, 가장 나중에 열린 괄호부터 닫혀야 해.

        // 예를 들어:
        // - "({[]})" → 올바른 문자열
        // - "([)]" → 괄호 개수는 맞지만 닫히는 순서가 틀림
        // - "(()" → 닫히지 않은 괄호가 남음
        // 제한 조건
        // - 1 ≤ s.length() ≤ 200,000
        // - s는 (, ), [, ], {, }로만 이루어져 있어.

        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0 ; i < s.length(); i++){
            char c = s.charAt(i);

            if(c == '(' || c == '[' || c == '{')
                stack.addLast(c);

            if(c == ')'){
                if(stack.isEmpty())
                    return false;

                if(stack.pollLast() != '(')
                    return false;
            }

            if(c == ']'){
                if(stack.isEmpty())
                    return false;

                if(stack.pollLast() != '[')
                    return false;
            }

            if(c == '}'){
                if(stack.isEmpty())
                    return false;

                if(stack.pollLast() != '{')
                    return false;
            }
        }

        if(stack.isEmpty())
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
        run("({[]})", true);
        run("()[]{}", true);
        run("([)]", false);
        run("(]", false);
        run("(()", false);
        run("]", false);
    }
}
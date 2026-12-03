import java.util.*;

public class 결제합계확인 {
    static boolean solution(int[] amounts, int target) {
        
        Arrays.sort(amounts);

        int left = 0;
        int right = amounts.length - 1;

        while(left < right){
            int value = amounts[left] + amounts[right];

            if(value == target){
                return true;
            }

            if(value > target)
                right -= 1;
            else
                left += 1;
        }

        return false;
    }

    static void run(int[] amounts, int target, boolean expected) {
        boolean actual = solution(amounts, target);
        System.out.println("결과: " + actual + " / 기대값: " + expected);
    }

    public static void main(String[] args) {
        run(new int[]{4, 1, 7, 5}, 9, true);
        run(new int[]{4, 1, 7}, 10, false);
        run(new int[]{5, 5}, 10, true);
        run(new int[]{6, 1}, 12, false);
    }
}
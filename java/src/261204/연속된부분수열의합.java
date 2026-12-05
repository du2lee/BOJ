import java.util.*;

public class 연속된부분수열의합 {
    static int[] solution(int[] sequence, int k) {

        int sum = 0;
        int left = 0;
        int right = 0;
        int length = Integer.MAX_VALUE;
        int[] answer = {left, right};
        
        for(int i = 0 ; i < sequence.length; i++){

            sum += sequence[i];
            right = i;

            if(sum == k && right - left < length){
                length = right - left;
                answer[0] = left;
                answer[1] = right;
            }

            if(sum > k){    // 합계가 목표값 보다 클 때
                while(left < right){
                    sum -= sequence[left];
                    left += 1;

                    if(sum == k && right - left < length){
                        length = right - left;
                        answer[0] = left;
                        answer[1] = right;
                    }
                        
                    if(sum < k)
                        break;
                }
            }
        }

        return answer;
    }

    static void run(int[] sequence, int k, int[] expected) {
        int[] actual = solution(sequence, k);
        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(new int[]{1, 2, 3, 4, 5}, 7, new int[]{2, 3});
        run(new int[]{1, 1, 1, 2, 3, 4, 5}, 5, new int[]{6, 6});
        run(new int[]{2, 2, 2, 2, 2}, 6, new int[]{0, 2});
    }
}
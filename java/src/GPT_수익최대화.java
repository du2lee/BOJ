import java.util.*;
import java.io.*;
import java.lang.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Solution s = new Solution();

        int n = 3;

        int[][] jobs = {{1,3,10},{2,5,20},{4,6,15},{6,7,5},{5,8,25}};

//        int[][] jobs = {{1,4,5},{4,5,5},{2,3,100}};

        System.out.println(s.solution(n, jobs));
    }
}

class Solution {

    public long solution(int n, int[][] jobs) {
        long[] dp = new long[n + 1];

        Arrays.sort(jobs, (x, y) -> { return Integer.compare(x[1], y[1]);});

        List<Integer> endpoint = new ArrayList<>();
        endpoint.add(0);

        for(int i = 1; i <= n; i++){
            int s = jobs[i - 1][0];
            int e = jobs[i - 1][1];
            int p = jobs[i - 1][2];

            // 이분탐색으로 현재 시작 전 시도할 수 있는 친구 인덱스 가져오기
            int prevIdx = upper_binary(0, i, s, endpoint);

            dp[i] = Math.max(dp[i - 1], dp[prevIdx] + p);

            endpoint.add(e);

        }

        return dp[n];
    }

    int upper_binary(int left, int right, int s, List<Integer> endpoint){

        while(left < right){
            int mid = (left + right) / 2;
            int value = endpoint.get(mid);

            if(value <= s)
                left = mid + 1;
            else
                right = mid;
        }

        return left - 1;
    }
}


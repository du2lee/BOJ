import java.util.*;
import java.io.*;
import java.lang.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Solution s = new Solution();

        int n = 7;

        int[][] counsel = {{3,10},{5,20},{1,10},{1,20},{2,15},{4,40},{2,200}};

        System.out.println(s.solution(n, counsel));
    }
}

class Solution {
    public long solution(int n, int[][] counsel) {

        long[] dp = new long[n + 1];

        for(int i = n - 1; i >= 0 ; i--){
            int time = counsel[i][0];
            int pay = counsel[i][1];


            dp[i] = dp[i + 1];
            if(n - i >= time)
                dp[i] = Math.max(dp[i], dp[i + time] + pay);
        }
        return dp[0];
    }
}


class Solution {
   public int minCostClimbingStairs(int[] cost) {
        int n =cost.length;
        int []  dp = new int[n+2];
        dp[0]=0;
        dp[1]=cost[0];
        for(int i = 2 ; i<=n+1;i++){
            dp[i] =Math.min(dp[i-1],dp[i-2])+(i-1>=n?0:cost[i-1]);
        }

        return dp[dp.length-1];


    }

}

class Solution {
    private int [][] dp ;
    public int maxProfit(int[] prices) {
        dp = new int[prices.length][2];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return maxProfitHelper(prices,0,true);
    }

  public int maxProfitHelper(int[] prices, int i, boolean canBuy) {
        if (i >= prices.length) return 0;

        int s = canBuy ? 1 : 0;
        if (dp[i][s] != -1) return dp[i][s];

        int skip = maxProfitHelper(prices, i + 1, canBuy);

        if (canBuy) {
            int buy = maxProfitHelper(prices, i + 1, false) - prices[i];
            dp[i][s] = Math.max(skip, buy);
        } else {
            int sell = prices[i] + maxProfitHelper(prices, i + 2, true);
            dp[i][s] = Math.max(skip, sell);
        }

        return dp[i][s];
    }

}

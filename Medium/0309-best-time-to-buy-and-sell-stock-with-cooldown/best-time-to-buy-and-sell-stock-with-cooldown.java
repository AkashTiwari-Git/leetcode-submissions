class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for (int[] r: dp){
            Arrays.fill(r, Integer.MAX_VALUE);
        }
        return f(0, 1, prices, prices.length, dp);
    }

    private static int f(int i, int b,  int[] prices, int n , int[][] dp){
        if (i >= n) return 0;

        int profit = 0;
        if (dp[i][b]!=Integer.MAX_VALUE) return dp[i][b];
        if (b==1){
            profit = Math.max(-prices[i] + f(i+1, 0, prices, n, dp), f(i+1, 1, prices, n, dp));
        }
        else {
            profit = Math.max(prices[i] + f(i+2,1, prices, n, dp), f(i+1, 0, prices, n, dp));
        }

        return dp[i][b] = profit;
    }
}
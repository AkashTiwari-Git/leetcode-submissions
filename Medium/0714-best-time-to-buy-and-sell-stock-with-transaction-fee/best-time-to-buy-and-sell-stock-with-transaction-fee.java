class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int[][] dp = new int[n+1][2];
        for (int[] r: dp){
            Arrays.fill(r, Integer.MAX_VALUE);
        }

        // for (int i = n-1 ; i >= 0; i--){
        //     for (int b = 0; b<=1; b++){
        //         int profit=0;
        //         if (b==1){
        //             profit = Math.max(-prices[i] + dp[i+1][0], dp[i+1][1]);
        //         }
        //         else {
        //             profit = Math.max(prices[i] -fee + dp[i+1][1], dp[i+1][0]);
        //         }

        //         dp[i][b] = profit;
        //     }
        // }


        return f(0,1,fee, prices, n, dp);
    }

    private static int f(int i, int b, int fee, int[] prices, int n, int[][] dp){
        if (i >= n) return 0;
        if (dp[i][b] != Integer.MAX_VALUE) return dp[i][b];
        int profit = 0;
        if (b==1){
            profit = Math.max(-prices[i] + f(i+1, 0,fee, prices, n, dp), f(i+1, 1,fee, prices, n, dp));
        }
        else {
            profit = Math.max(prices[i] -fee + f(i+1,1, fee, prices, n, dp), f(i+1, 0,fee, prices, n, dp));
        }

        return dp[i][b] = profit;
    }
}
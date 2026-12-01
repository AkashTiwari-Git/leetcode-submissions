class Solution {
    public long maximumProfit(int[] prices, int k) {
        long[][][] dp = new long[prices.length][k+1][3];
        for (long[][] g: dp){
            for (long[] r: g){
                Arrays.fill(r, Long.MIN_VALUE);
            }
        }
        return f2(0, k, 0, prices.length, prices, dp);
    }



    public static long f2(int i, int t, int s, int n, int[] prices, long[][][] dp){
        if (i == n) {
            return s == 0 ? 0 : Long.MIN_VALUE / 2;
        }
        if (t == 0) {
            return s == 0 ? 0 : Long.MIN_VALUE / 2;
        }
        if (dp[i][t][s] != Long.MIN_VALUE) return dp[i][t][s];
        long neutral = Long.MIN_VALUE / 2; long normal = Long.MIN_VALUE / 2; long sh = Long.MIN_VALUE / 2;
        // in neutral state

        if (s == 0){
            // there are 3 choices
            neutral = f2(i+1, t, 0, n, prices, dp);
            normal = -prices[i] + f2(i+1, t, 1, n, prices, dp);
            sh = prices[i] + f2(i+1, t, 2, n, prices, dp);

        } else if (s == 1){
            // this is a normal transaction where i need to sell the holding normal transaction.. i can either sell or ignore
            neutral = f2(i+1, t, s, n, prices, dp);
            normal = prices[i] + f2(i+1, t-1, 0, n, prices, dp);
        } else if (s == 2){
            // here is where i have to buy the next short selling transaction .. only if s != 1 ? .. and ignore
            neutral = f2(i+1, t, s, n, prices, dp);
            sh = -prices[i] + f2(i+1, t-1, 0, n , prices, dp);
        }
        return dp[i][t][s] = Math.max(neutral, Math.max(sh, normal));
    }
}
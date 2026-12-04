class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int[] r: dp){
            Arrays.fill(r, -1);
        }
        return f(n-1, amount, n, coins, dp);
    }

    private static int f(int i, int amount, int n, int[] coins, int[][] dp){
        if (amount == 0) return 1;
        if (i==0) {
            if (amount % coins[i] == 0) return 1;
            return 0;
        }

        // not take case 
        if (dp[i][amount] != -1) return dp[i][amount];
        int notTake = f(i-1, amount, n, coins, dp);
        int take = 0;
        if (coins[i] <= amount) {
            take = f(i, amount-coins[i], n, coins, dp);
        }

        return dp[i][amount] = notTake + take;
    }
}
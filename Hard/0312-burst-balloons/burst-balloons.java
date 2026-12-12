class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n+2];
        temp[0] = 1;
        for (int i = 0; i < n; i++){
            temp[i+1] = nums[i];
        }
        temp[n+1] = 1;
        int[][] dp = new int[n+2][n+2];
        for (int i = n; i >=1; i--){
            for (int j = 1; j <= n; j++){
                if (i > j) continue;
                int max = Integer.MIN_VALUE;
                for (int k = i; k <= j; k++){
                    int cost = temp[i-1] * temp[k] * temp[j+1] + dp[i][k-1] + dp[k+1][j];
                    max = Math.max(cost, max);
                }
                dp[i][j] = max;
            }
        }
        return dp[1][n];

    }
}
class Solution {
    public int minCost(int n, int[] cuts) {
        int k = cuts.length;
        int[] temp = new int[k+2];
        temp[0] = 0; 
        for (int i = 0; i < k; i++){
            temp[i+1] = cuts[i];
        }
        int[][] dp = new int[k+1][k+1];
        for (int[] r: dp){
            Arrays.fill(r, -1);
        }

        temp[k+1] = n;
        Arrays.sort(temp);
        return f(1, k, temp, dp);
    }

    private static int f(int i , int j, int[] cuts, int[][] dp){
        if (i > j) return 0;
        if (dp[i][j]!=-1) return dp[i][j];
        int mini = Integer.MAX_VALUE;
        for (int ind = i; ind <= j; ind++){
            int cost = cuts[j+1] - cuts[i-1] + f(i, ind-1, cuts, dp) + f(ind+1, j, cuts, dp);
            mini = Math.min(mini, cost);
        }
        return dp[i][j] = mini;
    }
}
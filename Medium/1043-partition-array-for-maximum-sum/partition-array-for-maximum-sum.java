class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int dp[] = new int[n+1];
        // Arrays.fill(dp, -1);
        for (int i = n-1; i >= 0; i--){
            int max = Integer.MIN_VALUE;
            int len = 0;
            int maxi = -1;
            // if(dp[i]!=-1) return dp[i];
            for (int j = i; j < Math.min(n, i+k); j++){
                len++;
                maxi = Math.max(arr[j], maxi);
                int cost = maxi*len + dp[j+1];
                max = Math.max(max, cost);
            }
        dp[i]= max;
        }
        return dp[0];
    }

    private static int f(int i, int n, int[] arr, int k, int[] dp){
        if (i==n) return 0;
        int max = Integer.MIN_VALUE;
        int len = 0;
        int maxi = -1;
        if(dp[i]!=-1) return dp[i];
        for (int j = i; j < Math.min(n, i+k); j++){
            len++;
            maxi = Math.max(arr[j], maxi);
            int cost = maxi*len + f(j+1, n, arr, k, dp);
            max = Math.max(max, cost);
        }
        return dp[i]= max;
    }
}
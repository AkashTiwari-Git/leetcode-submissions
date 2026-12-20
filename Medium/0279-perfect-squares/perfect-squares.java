class Solution {
    public int numSquares(int n) {
        int[] sq = new int[(int)Math.sqrt(n)]; 
        for (int i = 1; i <= sq.length; i++) {
            sq[i - 1] = i * i;
        }
        int[][] dp = new int[sq.length][n+1];
        for (int[] r: dp){
            Arrays.fill(r, -1);
        }
        System.out.print(Arrays.toString(sq));
        return f(sq.length-1, n, sq, dp);
    }

    

    private static int f(int i, int n, int[] sq, int[][] dp){
        // base case 
        if (n==0){
            return 0;
        }
        if (i==0) {
            return n / sq[i];
        }

        if (dp[i][n] != -1) return dp[i][n];
        
        int notPick = f(i-1, n, sq, dp);
        int pick = Integer.MAX_VALUE;
        if (sq[i] <= n) {
            pick = 1 + f(i, n-sq[i], sq, dp);
        }

        return dp[i][n] = Math.min(pick, notPick);
    }
}
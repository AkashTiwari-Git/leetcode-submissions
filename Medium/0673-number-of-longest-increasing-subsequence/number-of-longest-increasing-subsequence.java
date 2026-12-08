class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        int[] cnt = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(cnt, 1);
        int max = 0;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < i; j++){
                if (nums[i] > nums[j] && 1 + dp[j] > dp[i]){
                    dp[i] = 1 + dp[j];
                    cnt[i] = cnt[j];
                } else if (nums[i] > nums[j] && dp[j] + 1 == dp[i]){
                    cnt[i] += cnt[j];
                }
            }
            max = Math.max(max, dp[i]);
        }
        int nlis = 0;
        for (int i =0; i< n; i++){
            if (dp[i] == max) nlis += cnt[i];
        }
        return nlis;
    }
}
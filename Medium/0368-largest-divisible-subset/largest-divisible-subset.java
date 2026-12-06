class Solution {
    public List<Integer> largestDivisibleSubset(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        int[] hash = new int[n];
        Arrays.fill(dp, 1);
        Arrays.sort(arr);
        int max = 1, last = 0;
        for (int i = 0; i<n; i++){
            hash[i] = i;
            for(int prev = 0; prev<i; prev++){
                if (arr[i]%arr[prev]==0 && 1+dp[prev]>dp[i]){
                    dp[i] = 1 + dp[prev];
                    hash[i] = prev;
                }
                if(dp[i] > max){
                    max = dp[i];
                    last = i;
                };
            }
        }
        List<Integer> lis = new ArrayList<>();
        lis.add(arr[last]);
        while(hash[last]!=last){
            last = hash[last];
            lis.add(arr[last]);
        }
        return lis.reversed();
    }
}
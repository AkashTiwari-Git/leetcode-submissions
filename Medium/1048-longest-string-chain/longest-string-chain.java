class Solution {
    public int longestStrChain(String[] words) {
        int n = words.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int max = 1;
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        for (int i = 0 ; i < n; i++){
            for (int j = 0; j < i; j++){
                if (check(words[i], words[j]) && 1 + dp[j] > dp[i]){
                    dp[i] = 1+dp[j];
                }
            }
            if (dp[i] > max){
                max = dp[i];
            }
        }
        return max;
    }

    private static boolean check(String s1, String s2){
        if (s1.length() != s2.length() + 1) return false;
        int first = 0, second = 0;
        while (first < s1.length() && second < s2.length()) {
            if (s1.charAt(first) == s2.charAt(second)) {
                second++;
            }
            first++;
        }
        return second == s2.length();
    }
}
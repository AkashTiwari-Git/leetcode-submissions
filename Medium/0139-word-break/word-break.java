class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String> dict = new HashSet<>(wordDict);
        Boolean[] dp = new Boolean[s.length() + 1];
        return f(s, 0, dict, dp);
    }

    private static boolean f(String s , int start,  Set<String> dict, Boolean[] dp){
        if (start == s.length()) return true;
        if (dp[start]!=null) return dp[start];
        for (int end = start+1; end <=s.length(); end++){
            if (dict.contains(s.substring(start, end)) && f(s, end, dict, dp)) {
                return dp[start] = true;
            }
        }

        return dp[start] = false;
    }

    
}
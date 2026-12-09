class Solution {
    static {
        System.gc();
    }
    public int longestCommonSubsequence(String text1, String text2) {
        char[] s1 = text1.length() < text2.length() ? text1.toCharArray() : text2.toCharArray();
        char[] s2 = text1.length() < text2.length() ? text2.toCharArray() : text1.toCharArray();
        
        int[] dp = new int[s1.length + 1];
        
        for (int i = 0; i < s2.length; i++) {
            int prev = 0; 
            for (int j = 1; j <= s1.length; j++) {
                int temp = dp[j];
                if (s2[i] == s1[j - 1]) {
                    dp[j] = prev + 1;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prev = temp;
            }
        }
        return dp[s1.length];
    }
}

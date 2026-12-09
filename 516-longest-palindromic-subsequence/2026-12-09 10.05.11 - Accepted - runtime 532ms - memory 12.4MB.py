class Solution(object):
    def longestPalindromeSubseq(self, s):
        n = len(s)
        dp = [0] * n
        for i in range(n - 1, -1, -1):
            dp[i] = 1
            prev = 0
            for j in range(i + 1, n):
                temp = dp[j]
                if s[i] == s[j]:
                    dp[j] = 2 + prev
                else:
                    if dp[j - 1] > dp[j]:
                        dp[j] = dp[j - 1]
                prev = temp
        return dp[-1]
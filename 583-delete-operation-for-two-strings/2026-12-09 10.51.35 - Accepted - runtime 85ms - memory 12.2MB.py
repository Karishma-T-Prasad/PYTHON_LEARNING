class Solution(object):
    def minDistance(self, word1, word2):
        if len(word1) < len(word2):
            word1, word2 = word2, word1
        m, n = len(word1), len(word2)
        dp = [0] * (n + 1)
        for ch1 in word1:
            prev = 0
            for j in range(n):
                temp = dp[j + 1]
                if ch1 == word2[j]:
                    dp[j + 1] = 1 + prev
                elif dp[j] > dp[j + 1]:
                    dp[j + 1] = dp[j]
                prev = temp
        return m + n - 2 * dp[-1]
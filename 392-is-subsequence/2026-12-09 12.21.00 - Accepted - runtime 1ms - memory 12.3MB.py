class Solution(object):
    def isSubsequence(self, s, t):
        m, n = len(s), len(t)
        if m > n:
            return False
        i = 0
        for j in range(n):
            if i < m and s[i] == t[j]:
                i += 1
        return i == m
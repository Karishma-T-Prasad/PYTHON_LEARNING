class Solution(object):
    def countDigits(self, num):
        count = 0
        for ch in str(num):
            n = int(ch)
            if n != 0 and num % n == 0:
                count += 1
        return count

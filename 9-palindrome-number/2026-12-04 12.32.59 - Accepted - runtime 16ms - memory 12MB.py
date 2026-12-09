class Solution(object):
    def isPalindrome(self, x):
        if x<0:
            return False
        else:
            y= int(str(x)[::-1])
            if x==y:
                return True
            else:
                return False
        
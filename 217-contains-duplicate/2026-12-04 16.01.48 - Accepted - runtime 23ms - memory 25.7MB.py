class Solution(object):
    def containsDuplicate(self, nums):
        new= list(set(nums))
        if len(new)==len(nums):
            return False
        return True
        
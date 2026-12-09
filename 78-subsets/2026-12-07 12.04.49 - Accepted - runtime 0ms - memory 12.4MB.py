class Solution(object):
    def subsets(self, nums):
        op = [[]]
        for num in nums:
            op += [curr + [num] for curr in op]
        return op
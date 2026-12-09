class Solution(object):
    def permute(self, nums):
        op = []
        def backtrack(path):
            if len(path) == len(nums):
                op.append(path[:])
                return
            for num in nums:
                if num in path:
                    continue
                path.append(num)   
                backtrack(path)    
                path.pop()         
        backtrack([])
        return op
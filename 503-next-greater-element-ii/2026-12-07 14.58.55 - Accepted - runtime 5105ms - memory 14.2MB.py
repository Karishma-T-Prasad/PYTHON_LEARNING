class Solution(object):
    def nextGreaterElements(self, nums):
        op = []
        for idx in range(len(nums)):
            for j in range(idx + 1, len(nums)):
                if nums[j] > nums[idx]:
                    op.append(nums[j])
                    break
            else:
                for j in range(0, idx):
                    if nums[j] > nums[idx]:
                        op.append(nums[j])
                        break
                else:
                    op.append(-1)
        return op
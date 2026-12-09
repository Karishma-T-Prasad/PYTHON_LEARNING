class Solution(object):
    def nextGreaterElement(self, nums1, nums2):
        op= []
        for i in nums1:
            if i in nums2:
                idx = nums2.index(i)
                for j in range(idx+1, len(nums2)):
                    if nums2[j]>i:
                        op.append(nums2[j])
                        break
                else:
                    op.append(-1)
            else:
                op.append(-1)
        return op
class Solution(object):
    def shipWithinDays(self, weights, days):
        left, right = max(weights), sum(weights)
        while left <= right:
            mid = (left + right) // 2
            days_needed = 1
            current_load = 0
            for weight in weights:
                if current_load + weight > mid:
                    days_needed += 1
                    current_load = weight
                else:
                    current_load += weight      
            if days_needed <= days:
                right = mid - 1
            else:
                left = mid + 1    
        return left
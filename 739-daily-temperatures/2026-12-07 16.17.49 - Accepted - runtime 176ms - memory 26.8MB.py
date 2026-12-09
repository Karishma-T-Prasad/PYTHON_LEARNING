class Solution(object):
    def dailyTemperatures(self, temperatures):
        n = len(temperatures)
        op = [0] * n
        stack = [] 
        for i in range(n):
            while stack and temperatures[i] > temperatures[stack[-1]]:
                prev_idx = stack.pop()
                op[prev_idx] = i - prev_idx
            stack.append(i)
        return op
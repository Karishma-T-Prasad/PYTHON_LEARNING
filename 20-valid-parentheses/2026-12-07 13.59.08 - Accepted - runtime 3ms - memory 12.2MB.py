class Solution(object):
    def isValid(self, s):
        stack=[-1]
        for i in s:
            if i==")" and stack[-1]== "(":
                stack.pop()
            elif i=="}" and stack[-1]== "{":
                stack.pop()
            elif i=="]" and stack[-1]== "[":    
                stack.pop() 
            elif i in "({[":
                stack.append(i)
            else:
                return False
        return stack[-1]==-1
        
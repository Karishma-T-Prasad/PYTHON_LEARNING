class Solution(object):
    def spiralOrder(self, matrix):
        if not matrix:
            return []
        m, n = len(matrix), len(matrix[0])
        top, bottom = 0, m
        left, right = 0, n
        op = []
        while top < bottom and left < right:
            for j in range(left, right):
                op.append(matrix[top][j])
            top += 1
            for i in range(top, bottom):
                op.append(matrix[i][right - 1])
            right -= 1
            if top < bottom:
                for j in range(right - 1, left - 1, -1):
                    op.append(matrix[bottom - 1][j])
                bottom -= 1
            if left < right:
                for i in range(bottom - 1, top - 1, -1):
                    op.append(matrix[i][left])
                left += 1
        return op
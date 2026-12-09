class Solution(object):
    def uniquePathsWithObstacles(self, grid):
        if not grid or grid[0][0] == 1:
            return 0
        m, n = len(grid), len(grid[0])
        grid[0][0] = 1
        for i in range(m):
            for j in range(n):
                if i == 0 and j == 0:
                    continue
                if grid[i][j] == 1:
                    grid[i][j] = 0
                else:
                    from_above = grid[i - 1][j] if i > 0 else 0
                    from_left = grid[i][j - 1] if j > 0 else 0
                    grid[i][j] = from_above + from_left
        return grid[m - 1][n - 1]
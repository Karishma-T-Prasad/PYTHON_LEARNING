class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int rows = grid.length;
        int cols = grid[0].length;
        int totalCells = rows * cols;
        int[] queue = new int[totalCells];
        int maxArea = 0;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    int currentArea = 0;
                    int head = 0;
                    int tail = 0;
                    grid[r][c] = 0;
                    queue[tail++] = r * cols + c;
                    while (head < tail) {
                        int code = queue[head++];
                        currentArea++;
                        int currR = code / cols;
                        int currC = code % cols;
                        for (int d = 0; d < 4; d++) {
                            int nr = currR + dr[d];
                            int nc = currC + dc[d];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                                grid[nr][nc] = 0;
                                queue[tail++] = nr * cols + nc;
                            }
                        }
                    }
                    if (currentArea > maxArea) {
                        maxArea = currentArea;
                    }
                }
            }
        }
        return maxArea;
    }
}
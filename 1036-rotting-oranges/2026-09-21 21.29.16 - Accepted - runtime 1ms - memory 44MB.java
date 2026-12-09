class Solution {
    public int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0) return -1;
        int rows = grid.length;
        int cols = grid[0].length;
        int totalCells = rows * cols;
        int[] queue = new int[totalCells];
        int head = 0;
        int tail = 0;
        int freshCount = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue[tail++] = r * cols + c;
                } else if (grid[r][c] == 1) {
                    freshCount++;
                }
            }
        }
        if (freshCount == 0) return 0;
        int minutes = 0;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        while (head < tail && freshCount > 0) {
            int size = tail - head;
            minutes++;
            for (int i = 0; i < size; i++) {
                int code = queue[head++];
                int r = code / cols;
                int c = code % cols;
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        freshCount--;
                        queue[tail++] = nr * cols + nc;
                    }
                }
            }
        }
        return freshCount == 0 ? minutes : -1;
    }
}
class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
        if (heights == null || heights.length == 0 || heights[0].length == 0) return res;
        int rows = heights.length;
        int cols = heights[0].length;
        int totalCells = rows * cols;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];
        int[] queue = new int[totalCells];
        int head = 0, tail = 0;
        for (int r = 0; r < rows; r++) {
            pacific[r][0] = true;
            queue[tail++] = r * cols;
        }
        for (int c = 1; c < cols; c++) {
            pacific[0][c] = true;
            queue[tail++] = c;
        }
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        while (head < tail) {
            int code = queue[head++];
            int r = code / cols;
            int c = code % cols;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !pacific[nr][nc] && heights[nr][nc] >= heights[r][c]) {
                    pacific[nr][nc] = true;
                    queue[tail++] = nr * cols + nc;
                }
            }
        }
        head = 0;
        tail = 0;
        for (int r = 0; r < rows; r++) {
            atlantic[r][cols - 1] = true;
            queue[tail++] = r * cols + (cols - 1);
        }
        for (int c = 0; c < cols - 1; c++) {
            atlantic[rows - 1][c] = true;
            queue[tail++] = (rows - 1) * cols + c;
        }
        while (head < tail) {
            int code = queue[head++];
            int r = code / cols;
            int c = code % cols;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !atlantic[nr][nc] && heights[nr][nc] >= heights[r][c]) {
                    atlantic[nr][nc] = true;
                    queue[tail++] = nr * cols + nc;
                }
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    res.add(Arrays.asList(r, c));
                }
            }
        }
        return res;
    }
}
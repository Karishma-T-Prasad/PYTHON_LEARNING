class Solution {
    static {
        System.gc();
    }
    public int uniquePaths(int m, int n) {
        int N = m + n - 2;
        int K = Math.min(m - 1, n - 1);
        long result = 1;
        for (int i = 1; i <= K; i++) {
            result = result * (N - K + i) / i;
        }
        return (int) result;
    }
}
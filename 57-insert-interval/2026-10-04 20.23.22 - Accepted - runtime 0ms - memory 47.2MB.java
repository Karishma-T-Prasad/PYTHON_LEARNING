class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int i = 0;
        int start = newInterval[0];
        int end = newInterval[1];
        while (i < n && intervals[i][1] < start) {
            i++;
        }
        int leftCount = i;
        while (i < n && intervals[i][0] <= end) {
            if (intervals[i][0] < start) start = intervals[i][0];
            if (intervals[i][1] > end) end = intervals[i][1];
            i++;
        }
        int[][] res = new int[leftCount + 1 + (n - i)][2];
        for (int j = 0; j < leftCount; j++) {
            res[j] = intervals[j];
        }
        res[leftCount] = new int[]{start, end};
        for (int j = i; j < n; j++) {
            res[leftCount + 1 + (j - i)] = intervals[j];
        }
        return res;
    }
}
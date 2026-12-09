class Solution {
    public int[][] merge(int[][] intervals) {
        int max = 0;
        for (int[] interval : intervals) {
            if (interval[0] > max) max = interval[0];
            if (interval[1] > max) max = interval[1];
        }
        int[] starts = new int[max + 1];
        int[] ends = new int[max + 1];
        for (int[] interval : intervals) {
            starts[interval[0]]++;
            ends[interval[1]]++;
        }
        int[][] res = new int[intervals.length][2];
        int count = 0;
        int currentStart = -1;
        int activeIntervals = 0;
        for (int i = 0; i <= max; i++) {
            if (starts[i] > 0) {
                if (activeIntervals == 0) {
                    currentStart = i;
                }
                activeIntervals += starts[i];
            }
            if (ends[i] > 0) {
                activeIntervals -= ends[i];
                if (activeIntervals == 0) {
                    res[count][0] = currentStart;
                    res[count][1] = i;
                    count++;
                }
            }
        }
        int[][] finalRes = new int[count][2];
        System.arraycopy(res, 0, finalRes, 0, count);
        return finalRes;
    }
}
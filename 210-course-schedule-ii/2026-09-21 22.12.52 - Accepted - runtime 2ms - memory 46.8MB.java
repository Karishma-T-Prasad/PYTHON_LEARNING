class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        int len = prerequisites.length;
        int[] head = new int[numCourses];
        java.util.Arrays.fill(head, -1);
        int[] next = new int[len];
        int[] to = new int[len];
        for (int i = 0; i < len; i++) {
            int u = prerequisites[i][1];
            int v = prerequisites[i][0];
            inDegree[v]++;
            to[i] = v;
            next[i] = head[u];
            head[u] = i;
        }
        int[] order = new int[numCourses];
        int index = 0;
        int qHead = 0;
        int qTail = 0;
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                order[qTail++] = i;
            }
        }
        while (qHead < qTail) {
            int u = order[qHead++];
            index++;
            int e = head[u];
            while (e != -1) {
                int v = to[e];
                if (--inDegree[v] == 0) {
                    order[qTail++] = v;
                }
                e = next[e];
            }
        }
        return index == numCourses ? order : new int[0];
    }
}
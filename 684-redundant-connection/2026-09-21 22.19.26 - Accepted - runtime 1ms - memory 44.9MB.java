class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        int[] rank = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < n; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int rootU = u;
            while (rootU != parent[rootU]) {
                parent[rootU] = parent[parent[rootU]];
                rootU = parent[rootU];
            }
            int rootV = v;
            while (rootV != parent[rootV]) {
                parent[rootV] = parent[parent[rootV]];
                rootV = parent[rootV];
            }
            if (rootU == rootV) {
                return edges[i];
            }
            if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else {
                parent[rootV] = rootU;
                rank[rootU]++;
            }
        }
        return new int[0];
    }
}
import java.util.*;

class Solution {
    class DSU {
        int[] parent;

        public DSU(int size) {
            parent = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
        }

        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]);
        }

        public void union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
            }
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DSU dsu = new DSU(n);
        Map<String, Integer> emailToAccNode = new HashMap<>();

        for (int i = 0; i < n; i++) {
            List<String> acc = accounts.get(i);
            for (int j = 1; j < acc.size(); j++) {
                String email = acc.get(j);
                if (!emailToAccNode.containsKey(email)) {
                    emailToAccNode.put(email, i);
                } else {
                    dsu.union(i, emailToAccNode.get(email));
                }
            }
        }

        Map<Integer, List<String>> componentMap = new HashMap<>();
        for (Map.Entry<String, Integer> entry : emailToAccNode.entrySet()) {
            int root = dsu.find(entry.getValue());
            componentMap.computeIfAbsent(root, x -> new ArrayList<>()).add(entry.getKey());
        }

        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> entry : componentMap.entrySet()) {
            List<String> emails = entry.getValue();
            Collections.sort(emails);
            List<String> mergedAccount = new ArrayList<>();
            mergedAccount.add(accounts.get(entry.getKey()).get(0));
            mergedAccount.addAll(emails);
            result.add(mergedAccount);
        }

        return result;
    }
}
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int pu = find(parent, requests[j][0]);
            int pv = find(parent, requests[j][1]);

            if (pu == pv) {
                result[j] = true;
                continue;
            }

            boolean canMerge = true;
            for (int[] res : restrictions) {
                int px = find(parent, res[0]);
                int py = find(parent, res[1]);

                if ((px == pu && py == pv) || (px == pv && py == pu)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                union(parent, rank, pu, pv);
                result[j] = true;
            } else {
                result[j] = false;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int[] rank, int a, int b) {
        if (rank[a] < rank[b]) {
            parent[a] = b;
        } else if (rank[a] > rank[b]) {
            parent[b] = a;
        } else {
            parent[b] = a;
            rank[a]++;
        }
    }
}
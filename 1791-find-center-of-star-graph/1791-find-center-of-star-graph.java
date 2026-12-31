class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int nodes = n+1;
        int [] degree = new int [nodes+1];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            degree[u]++;
            degree[v]++;
        }

        for(int i=0 ; i<=nodes ; i++) {
            if(degree[i] == n) return i;
        }

        return -1;
    }
}
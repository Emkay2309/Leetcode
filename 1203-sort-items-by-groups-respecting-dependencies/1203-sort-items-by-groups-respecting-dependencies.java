class Solution {
    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int size) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) q.add(i);
        }

        while (!q.isEmpty()) {
            int node = q.poll();
            res.add(node);

            for (int nxt : graph.get(node)) {
                indegree[nxt]--;
                if (indegree[nxt] == 0) q.add(nxt);
            }
        }
        return res.size() == size ? res : new ArrayList<>();
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign new group IDs to items without groups
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }

        // ---------- Create Graphs ----------
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) groupGraph.add(new ArrayList<>());
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());

        int[] groupInd = new int[m];
        int[] itemInd = new int[n];

        // ---------- Build Graph Edges ----------
        for (int i = 0; i < n; i++) {
            int g2 = group[i];

            for (int pre : beforeItems.get(i)) {

                // Item → Item
                itemGraph.get(pre).add(i);
                itemInd[i]++;

                // Group → Group (only when different groups)
                int g1 = group[pre];
                if (g1 != g2) {
                    groupGraph.get(g1).add(g2);
                    groupInd[g2]++;
                }
            }
        }

        // ---------- Topo Sort ----------
        List<Integer> groupOrder = topoSort(groupGraph, groupInd, m);
        List<Integer> itemOrder = topoSort(itemGraph, itemInd, n);

        if (groupOrder.isEmpty() || itemOrder.isEmpty()) return new int[0];

        // ---------- Collect Items Under Each Group ----------
        List<List<Integer>> groupedItems = new ArrayList<>();
        for (int i = 0; i < m; i++) groupedItems.add(new ArrayList<>());

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // ---------- Build Final Answer ----------
        List<Integer> ans = new ArrayList<>();

        for (int g : groupOrder) {
            ans.addAll(groupedItems.get(g));
        }

        return ans.stream().mapToInt(i -> i).toArray();
    }
}

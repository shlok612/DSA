
class Solution {

    int time = 0;

    public List<List<Integer>> criticalConnections(
        int n, List<List<Integer>> connections) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(List<Integer> edge : connections) {
            int u = edge.get(0);
            int v = edge.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        List<List<Integer>> bridge = new ArrayList<>();

        int[] vis = new int[n];
        int[] tin = new int[n];
        int[] low = new int[n];

        for(int i = 0; i < n; i++) {
            if(vis[i] == 0) {
                bridges(i, -1, vis, tin, low, adj, bridge);
            }
        }

        return bridge;
    }

    public void bridges(
        int node, int parent,
        int[] vis, int[] tin, int[] low,
        ArrayList<ArrayList<Integer>> adj,
        List<List<Integer>> bridge) {

        vis[node] = 1;

        tin[node] = low[node] = time++;

        for(Integer i : adj.get(node)) {

            if(i == parent) {
                continue;
            }

            if(vis[i] == 0) {

                bridges(i, node, vis, tin, low, adj, bridge);

                low[node] = Math.min(low[node], low[i]);

                if(low[i] > tin[node]) {
                    bridge.add(Arrays.asList(node, i));
                }
            }
            else {
                low[node] = Math.min(low[node], tin[i]);
            }
        }
    }
}

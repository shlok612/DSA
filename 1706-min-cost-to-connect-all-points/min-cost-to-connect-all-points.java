
import java.util.*;

class Solution {

    class DSU {
        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];

            for(int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if(parent[x] == x) return x;

            parent[x] = find(parent[x]);
            return parent[x];
        }

        void union(int u, int v) {
            int ultu = find(u);
            int ultv = find(v);

            if(ultu == ultv) return;

            if(size[ultu] < size[ultv]) {
                parent[ultu] = ultv;
                size[ultv] += size[ultu];
            }
            else {
                parent[ultv] = ultu;
                size[ultu] += size[ultv];
            }
        }
    }

    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        List<int[]> edges = new ArrayList<>();

        // Generate all possible edges
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {

                int dist = Math.abs(points[i][0] - points[j][0])
                         + Math.abs(points[i][1] - points[j][1]);

                edges.add(new int[]{i, j, dist});
            }
        }

        // Sort edges by weight
        edges.sort((a, b) -> Integer.compare(a[2], b[2]));

        DSU ds = new DSU(n);

        int cost = 0;
        int count = 0;

        // Kruskal's algorithm
        for(int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if(ds.find(u) != ds.find(v)) {

                ds.union(u, v);

                cost += wt;
                count++;

                if(count == n - 1) break;
            }
        }

        return cost;
    }
}

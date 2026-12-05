
import java.util.*;

class Solution {

    public int closestMeetingNode(int[] edges, int node1, int node2) {
        int n = edges.length;

        int[] dist1 = new int[n];
        int[] dist2 = new int[n];

        Arrays.fill(dist1, -1);
        Arrays.fill(dist2, -1);

        // Calculate distances from node1
        findDistances(edges, node1, dist1);

        // Calculate distances from node2
        findDistances(edges, node2, dist2);

        int ans = -1;
        int minDist = Integer.MAX_VALUE;

        // Find the closest meeting node
        for (int i = 0; i < n; i++) {

            if (dist1[i] != -1 && dist2[i] != -1) {

                int maxDist = Math.max(dist1[i], dist2[i]);

                if (maxDist < minDist) {
                    minDist = maxDist;
                    ans = i;
                }
            }
        }

        return ans;
    }

    private void findDistances(int[] edges, int node, int[] dist) {

        int d = 0;

        while (node != -1 && dist[node] == -1) {

            dist[node] = d;

            d++;
            node = edges[node];
        }
    }
}

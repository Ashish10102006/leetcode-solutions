
import java.util.*;

class Pair {
    int distance;
    int node;

    Pair(int distance, int node) {
        this.distance = distance;
        this.node = node;
    }
}

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // 1. Create Adjacency List
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // 2. Add directed edges
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];

            adj.get(u).add(new ArrayList<>(Arrays.asList(v, weight)));
        }

        // 3. Create Min Heap
        PriorityQueue<Pair> pq =
            new PriorityQueue<>((x, y) -> x.distance - y.distance);

        // 4. Initialize distances
        int[] dist = new int[n + 1];
        Arrays.fill(dist, (int) 1e9);

        dist[k] = 0;
        pq.add(new Pair(0, k));

        // 5. Apply Dijkstra
        while (!pq.isEmpty()) {

            int distance = pq.peek().distance;
            int node = pq.peek().node;
            pq.poll();

            if (distance > dist[node]) continue;

            for (int i = 0; i < adj.get(node).size(); i++) {

                int adjNode = adj.get(node).get(i).get(0);
                int edgeWeight = adj.get(node).get(i).get(1);

                if (distance + edgeWeight < dist[adjNode]) {

                    dist[adjNode] = distance + edgeWeight;

                    pq.add(new Pair(dist[adjNode], adjNode));
                }
            }
        }

        // 6. Find maximum distance
        int maxTime = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == (int) 1e9) {
                return -1;
            }

            maxTime = Math.max(maxTime, dist[i]);
        }

        return maxTime;
    }
}

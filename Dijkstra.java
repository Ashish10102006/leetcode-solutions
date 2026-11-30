import java.util.*;

class Pair {
    int distance;
    int node;

    Pair(int distance, int node) {
        this.distance = distance;
        this.node = node;
    }
}

class Dijkstra {
    public int[] dijkstra(int V, ArrayList<ArrayList<Integer>> edges, int S) {
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (ArrayList<Integer> edge : edges) {
            int u = edge.get(0);
            int v = edge.get(1);
            int weight = edge.get(2);
            adj.get(u).add(new ArrayList<>(Arrays.asList(v, weight)));
            adj.get(v).add(new ArrayList<>(Arrays.asList(u, weight)));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((x, y) -> x.distance - y.distance);

        int dists[] = new int[V];
        Arrays.fill(dists, (int) 1e9);

        dists[S] = 0;
        pq.add(new Pair(0, S));

        while (!pq.isEmpty()) {

            int dist = pq.peek().distance;
            int node = pq.peek().node;
            pq.poll();

            // Skip outdated entries
            if (dist > dists[node])
                continue;

            for (int i = 0; i < adj.get(node).size(); i++) {

                int edgeWeight = adj.get(node).get(i).get(1);
                int adjNode = adj.get(node).get(i).get(0);

                if (dist + edgeWeight < dists[adjNode]) {

                    dists[adjNode] = dist + edgeWeight;

                    pq.add(new Pair(dists[adjNode], adjNode));
                }
            }
        }

        return dists;
    }

    public static void main(String[] args) {

        int V = 5;
        int S = 0;

        ArrayList<ArrayList<Integer>> edges = new ArrayList<>();

        edges.add(new ArrayList<>(Arrays.asList(0, 1, 2)));
        edges.add(new ArrayList<>(Arrays.asList(0, 2, 4)));
        edges.add(new ArrayList<>(Arrays.asList(1, 2, 1)));
        edges.add(new ArrayList<>(Arrays.asList(1, 3, 7)));
        edges.add(new ArrayList<>(Arrays.asList(2, 4, 3)));
        edges.add(new ArrayList<>(Arrays.asList(3, 4, 1)));

        Dijkstra obj = new Dijkstra();

        int[] ans = obj.dijkstra(V, edges, S);

        System.out.println(Arrays.toString(ans));
    }
}
/*
 * 
 * Approach:
 * Greedy Approach(To select the node with the minimum distance at each step)
 * +
 * Adjacency List(To store the graph along with its neighbouring nodes and edge
 * weights)
 * +
 * Min-Heap (Priority Queue) (To efficiently get the node with the minimum
 * distance)
 * +
 * Relaxation(To update the distance whenever we find a shorter path to a node)
 */
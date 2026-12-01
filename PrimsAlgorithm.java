
import java.util.*;

class Pair {
    int weight;
    int node;
    int parent;

    Pair(int weight, int node, int parent) {
        this.weight = weight;
        this.node = node;
        this.parent = parent;
    }
}

class Solution {

    public int spanningTree(int V, List<List<List<Integer>>> adj) {

        PriorityQueue<Pair> pq = new PriorityQueue<>((x, y) -> x.weight - y.weight);

        pq.add(new Pair(0, 0, -1));

        int sum = 0;

        boolean visited[] = new boolean[V];

        while (!pq.isEmpty()) {

            Pair current = pq.poll();

            int weight = current.weight;
            int node = current.node;
            int parent = current.parent;

            if (visited[node])
                continue;

            visited[node] = true;
            sum += weight;

            for (List<Integer> edge : adj.get(node)) {

                int adjNode = edge.get(0);
                int adjWeight = edge.get(1);

                if (!visited[adjNode]) {
                    pq.add(new Pair(adjWeight, adjNode, node));
                }
            }
        }

        return sum;
    }
}

public class PrimsAlgorithm {

    public static void main(String[] args) {

        int V = 5;

        List<List<List<Integer>>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Add undirected weighted edges

        // 0 -- 1 (2)
        adj.get(0).add(Arrays.asList(1, 2));
        adj.get(1).add(Arrays.asList(0, 2));

        // 0 -- 3 (6)
        adj.get(0).add(Arrays.asList(3, 6));
        adj.get(3).add(Arrays.asList(0, 6));

        // 1 -- 2 (3)
        adj.get(1).add(Arrays.asList(2, 3));
        adj.get(2).add(Arrays.asList(1, 3));

        // 1 -- 3 (8)
        adj.get(1).add(Arrays.asList(3, 8));
        adj.get(3).add(Arrays.asList(1, 8));

        // 1 -- 4 (5)
        adj.get(1).add(Arrays.asList(4, 5));
        adj.get(4).add(Arrays.asList(1, 5));

        // 2 -- 4 (7)
        adj.get(2).add(Arrays.asList(4, 7));
        adj.get(4).add(Arrays.asList(2, 7));

        Solution obj = new Solution();

        int result = obj.spanningTree(V, adj);

        System.out.println("Minimum Spanning Tree Weight: " + result);
    }
}
/*
Prim's Algorithm
- Start from any vertex.
- Select the minimum-weight edge connecting the visited vertices to an unvisited vertex.
- Repeat until all vertices are visited.
Greedy + Priority Queue
*/

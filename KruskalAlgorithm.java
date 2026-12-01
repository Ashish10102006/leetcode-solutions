
import java.util.*;

// Store edge information
class Edge {
    int u;
    int v;
    int weight;

    Edge(int u, int v, int weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }
}

// Disjoint Set Union
class DisjointSet {

    int[] parent;
    int[] size;

    DisjointSet(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    // Find ultimate parent with path compression
    int findUPar(int node) {

        if (node == parent[node]) {
            return node;
        }

        return parent[node] = findUPar(parent[node]);
    }

    // Union by size
    void unionBySize(int u, int v) {

        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);

        if (ulp_u == ulp_v)
            return;

        if (size[ulp_u] < size[ulp_v]) {
            parent[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        } else {
            parent[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        }
    }
}

class Solution {

    public int spanningTree(int V, List<List<List<Integer>>> adj) {

        List<Edge> edges = new ArrayList<>();

        // Extract all undirected edges
        for (int u = 0; u < V; u++) {

            for (List<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int wt = edge.get(1);

                if (u < v) {
                    edges.add(new Edge(u, v, wt));
                }
            }
        }

        // Sort edges by increasing weight
        Collections.sort(edges,
                (a, b) -> Integer.compare(a.weight, b.weight));

        DisjointSet ds = new DisjointSet(V);

        int mstWeight = 0;
        int count = 0;

        // Process edges
        for (Edge edge : edges) {

            int u = edge.u;
            int v = edge.v;
            int wt = edge.weight;

            // Check whether they belong to different components
            if (ds.findUPar(u) != ds.findUPar(v)) {

                mstWeight += wt;
                count++;

                ds.unionBySize(u, v);

                if (count == V - 1) {
                    break;
                }
            }
        }

        return mstWeight;
    }
}

public class KruskalAlgorithm {

    public static void main(String[] args) {

        int V = 5;

        List<List<List<Integer>>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Add undirected edges

        adj.get(0).add(Arrays.asList(1, 2));
        adj.get(1).add(Arrays.asList(0, 2));

        adj.get(0).add(Arrays.asList(3, 6));
        adj.get(3).add(Arrays.asList(0, 6));

        adj.get(1).add(Arrays.asList(2, 3));
        adj.get(2).add(Arrays.asList(1, 3));

        adj.get(1).add(Arrays.asList(3, 8));
        adj.get(3).add(Arrays.asList(1, 8));

        adj.get(1).add(Arrays.asList(4, 5));
        adj.get(4).add(Arrays.asList(1, 5));

        adj.get(2).add(Arrays.asList(4, 7));
        adj.get(4).add(Arrays.asList(2, 7));

        Solution obj = new Solution();

        int ans = obj.spanningTree(V, adj);

        System.out.println("MST Weight: " + ans);
    }
}
/*
Kruskal's Algorithm
- Sort all edges by increasing weight.
- Pick the smallest edge.
- If it forms a cycle, skip it.
- Otherwise, include it in MST.
- Stop after selecting V-1 edges.
*/    

import java.util.*;
class Pair
{
    int weight;
    int node;

    Pair(int weight,int node)
    {
        this.weight=weight;
        this.node=node;
    }
}
class Solution {
    public int minCostConnectPoints(int[][] points) {
        int V=points.length;

        PriorityQueue<Pair> pq= new PriorityQueue<>((x,y)->x.weight-y.weight);

        boolean visited[]=new boolean[V];

        pq.add(new Pair(0,0));

        int sum=0;
        int count=0;

        while(!pq.isEmpty() && count<V)
        {
            Pair current=pq.poll();
            int weight = current.weight;
            int node = current.node;

            if(visited[node]) continue;
            
            visited[node]=true;
            sum+=weight;
            count++;

            for(int i=0;i<V;i++){

                if(!visited[i])
                {
                    int distance =
                        Math.abs(points[node][0] - points[i][0])
                        + Math.abs(points[node][1] - points[i][1]);

                    pq.add(new Pair(distance,i));    
                }
            }
        }
        return sum;
    }
}
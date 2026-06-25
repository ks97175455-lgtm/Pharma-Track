package co4_shortestpath;

public class BellmanFord {

    class Edge {

        int source;
        int destination;
        int weight;

        Edge(int source,
             int destination,
             int weight) {

            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    static final int V = 6;
    static final int E = 9;

    Edge[] edges;

    public BellmanFord() {

        edges = new Edge[E];

        edges[0] = new Edge(0,1,4);
        edges[1] = new Edge(0,2,2);
        edges[2] = new Edge(1,2,1);
        edges[3] = new Edge(1,3,5);
        edges[4] = new Edge(2,3,8);
        edges[5] = new Edge(2,4,10);
        edges[6] = new Edge(3,4,2);
        edges[7] = new Edge(3,5,6);
        edges[8] = new Edge(4,5,3);
    }

    public void shortestPath(int source) {

        int[] dist = new int[V];

        for(int i=0;i<V;i++)
            dist[i]=Integer.MAX_VALUE;

        dist[source]=0;

        for(int i=1;i<V;i++){

            for(Edge edge:edges){

                if(dist[edge.source]!=Integer.MAX_VALUE &&
                        dist[edge.source]+edge.weight
                                < dist[edge.destination]){

                    dist[edge.destination]=
                            dist[edge.source]
                                    + edge.weight;
                }
            }
        }

        System.out.println("\nBellman Ford Result");

        for(int i=0;i<V;i++){

            System.out.println(
                    "Node "+i+
                            " -> "+
                            dist[i]);
        }
    }

}
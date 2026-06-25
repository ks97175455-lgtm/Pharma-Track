package co4_shortestpath;

public class Dijkstra {

    static final int V = 6;

    int minDistance(int dist[],
                    boolean visited[]) {

        int min = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < V; i++) {

            if (!visited[i] &&
                    dist[i] <= min) {

                min = dist[i];
                index = i;
            }
        }

        return index;
    }

    public void shortestPath(int graph[][],
                             int source) {

        int dist[] = new int[V];

        boolean visited[] =
                new boolean[V];

        for (int i = 0; i < V; i++) {

            dist[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }

        dist[source] = 0;

        for (int count = 0;
             count < V - 1;
             count++) {

            int u =
                    minDistance(
                            dist,
                            visited);

            visited[u] = true;

            for (int v = 0;
                 v < V;
                 v++) {

                if (!visited[v]
                        && graph[u][v] != 0
                        && dist[u] != Integer.MAX_VALUE
                        && dist[u] + graph[u][v]
                        < dist[v]) {

                    dist[v] =
                            dist[u]
                                    + graph[u][v];
                }
            }
        }

        printSolution(dist);
    }

    void printSolution(int dist[]) {

        System.out.println(
                "\nShortest Distance from Source");

        for (int i = 0;
             i < V;
             i++) {

            System.out.println(
                    "Node "
                            + i
                            + " -> "
                            + dist[i]);
        }
    }

    public static int[][] sampleGraph() {

        return new int[][]{

                {0,4,2,0,0,0},

                {4,0,1,5,0,0},

                {2,1,0,8,10,0},

                {0,5,8,0,2,6},

                {0,0,10,2,0,3},

                {0,0,0,6,3,0}
        };
    }
}
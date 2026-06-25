package co4_shortestpath;

public class FloydWarshall {

    static final int INF = 99999;
    static final int V = 6;

    public void shortestPath(int graph[][]) {

        int dist[][] = new int[V][V];

        // Copy graph to distance matrix
        for (int i = 0; i < V; i++) {

            for (int j = 0; j < V; j++) {

                dist[i][j] = graph[i][j];
            }
        }

        // Floyd Warshall Algorithm
        for (int k = 0; k < V; k++) {

            for (int i = 0; i < V; i++) {

                for (int j = 0; j < V; j++) {

                    if (dist[i][k] != INF &&
                            dist[k][j] != INF &&
                            dist[i][k] + dist[k][j]
                                    < dist[i][j]) {

                        dist[i][j] =
                                dist[i][k]
                                        + dist[k][j];
                    }
                }
            }
        }

        printSolution(dist);
    }

    private void printSolution(int dist[][]) {

        System.out.println("\nAll Pairs Shortest Path\n");

        for (int i = 0; i < V; i++) {

            for (int j = 0; j < V; j++) {

                if (dist[i][j] == INF)

                    System.out.print("INF ");

                else

                    System.out.print(
                            dist[i][j] + "\t");
            }

            System.out.println();
        }
    }

    public static int[][] sampleGraph() {

        return new int[][]{

                {0,4,2,INF,INF,INF},

                {4,0,1,5,INF,INF},

                {2,1,0,8,10,INF},

                {INF,5,8,0,2,6},

                {INF,INF,10,2,0,3},

                {INF,INF,INF,6,3,0}
        };
    }
}
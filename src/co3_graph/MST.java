package co3_graph;

public class MST {

    private static final int INF = 999999;

    public void primsMST(int[][] graph,
                          int vertices) {

        boolean[] selected =
                new boolean[vertices];

        selected[0] = true;

        int edgeCount = 0;

        System.out.println("\nMinimum Spanning Tree:");

        while (edgeCount < vertices - 1) {

            int min = INF;
            int x = 0;
            int y = 0;

            for (int i = 0;
                 i < vertices;
                 i++) {

                if (selected[i]) {

                    for (int j = 0;
                         j < vertices;
                         j++) {

                        if (!selected[j]
                                && graph[i][j] != 0) {

                            if (graph[i][j] < min) {

                                min = graph[i][j];
                                x = i;
                                y = j;
                            }
                        }
                    }
                }
            }

            System.out.println(
                    x + " - " + y
                            + " Cost: "
                            + graph[x][y]);

            selected[y] = true;

            edgeCount++;
        }
    }
}
package co3_graph;

public class DFS {

    private boolean[] visited;

    public void dfsTraversal(Graph graph,
                             int startVertex) {

        visited =
                new boolean[graph.getVertices()];

        System.out.print("\nDFS Traversal: ");

        dfs(graph, startVertex);

        System.out.println();
    }

    private void dfs(Graph graph,
                     int vertex) {

        visited[vertex] = true;

        System.out.print(vertex + " ");

        int[][] matrix =
                graph.getAdjacencyMatrix();

        for (int i = 0;
             i < graph.getVertices();
             i++) {

            if (matrix[vertex][i] == 1
                    && !visited[i]) {

                dfs(graph, i);
            }
        }
    }
}
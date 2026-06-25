package co3_graph;

import java.util.LinkedList;
import java.util.Queue;

public class BFS {

    public void bfsTraversal(Graph graph, int startVertex) {

        boolean[] visited =
                new boolean[graph.getVertices()];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[startVertex] = true;
        queue.add(startVertex);

        System.out.print("\nBFS Traversal: ");

        while (!queue.isEmpty()) {

            int vertex = queue.poll();

            System.out.print(vertex + " ");

            int[][] matrix =
                    graph.getAdjacencyMatrix();

            for (int i = 0;
                 i < graph.getVertices();
                 i++) {

                if (matrix[vertex][i] == 1
                        && !visited[i]) {

                    visited[i] = true;
                    queue.add(i);
                }
            }
        }

        System.out.println();
    }
}
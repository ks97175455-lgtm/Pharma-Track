package co4_shortestpath;

import java.util.Stack;

public class TopologicalSort {

    private int vertices;
    private int[][] adjacencyMatrix;

    public TopologicalSort(int vertices) {

        this.vertices = vertices;
        adjacencyMatrix =
                new int[vertices][vertices];
    }

    // Add Edge
    public void addEdge(int source,
                        int destination) {

        adjacencyMatrix[source][destination] = 1;
    }

    // Topological Sort
    public void sort() {

        boolean[] visited =
                new boolean[vertices];

        Stack<Integer> stack =
                new Stack<>();

        for (int i = 0;
             i < vertices;
             i++) {

            if (!visited[i]) {

                dfs(i, visited, stack);
            }
        }

        System.out.print(
                "\nMedicine Supply Order: ");

        while (!stack.isEmpty()) {

            System.out.print(
                    stack.pop() + " ");
        }

        System.out.println();
    }

    private void dfs(int vertex,
                     boolean[] visited,
                     Stack<Integer> stack) {

        visited[vertex] = true;

        for (int i = 0;
             i < vertices;
             i++) {

            if (adjacencyMatrix[vertex][i] == 1
                    && !visited[i]) {

                dfs(i,
                        visited,
                        stack);
            }
        }

        stack.push(vertex);
    }
}
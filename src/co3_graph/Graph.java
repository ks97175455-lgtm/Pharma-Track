package co3_graph;

import java.util.LinkedList;
import java.util.Queue;

public class Graph {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    @SuppressWarnings("unchecked")
    public Graph(int vertices) {

        this.vertices = vertices;

        adjList = new LinkedList[vertices];

        for (int i = 0; i < vertices; i++) {

            adjList[i] = new LinkedList<>();
        }
    }

    // Add Edge
    public void addEdge(int source,
                        int destination) {

        adjList[source].add(destination);

        adjList[destination].add(source);
    }

    // BFS
    public void bfs(int start) {

        boolean[] visited =
                new boolean[vertices];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[start] = true;

        queue.offer(start);

        System.out.print("\nBFS Traversal : ");

        while (!queue.isEmpty()) {

            int current =
                    queue.poll();

            System.out.print(current + " ");

            for (int neighbour :
                    adjList[current]) {

                if (!visited[neighbour]) {

                    visited[neighbour] = true;

                    queue.offer(neighbour);
                }
            }
        }

        System.out.println();
    }

    // DFS
    public void dfs(int start) {

        boolean[] visited =
                new boolean[vertices];

        System.out.print("\nDFS Traversal : ");

        dfsUtil(start,
                visited);

        System.out.println();
    }

    private void dfsUtil(int vertex,
                         boolean[] visited) {

        visited[vertex] = true;

        System.out.print(vertex + " ");

        for (int neighbour :
                adjList[vertex]) {

            if (!visited[neighbour]) {

                dfsUtil(neighbour,
                        visited);
            }
        }
    }

    // Sample Graph
    public static Graph sampleGraph() {

        Graph graph =
                new Graph(6);

        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(1,4);
        graph.addEdge(2,5);

        return graph;
    }

	public int[][] getAdjacencyMatrix() {
		// TODO Auto-generated method stub
		return null;
	}

	public int getVertices() {
		// TODO Auto-generated method stub
		return 0;
	}
}
// Ques no. 25 : Write a Program to implement DFS of graph.

import java.util.*;

// Graph class
class Graph {
    private int vertices; // Number of vertices
    private LinkedList<Integer>[] adjList;

    // Constructor
    Graph(int v) {
        vertices = v;
        adjList = new LinkedList[v];
        for (int i = 0; i < v; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Add edge to the graph (undirected)
    void addEdge(int src, int dest) {
        adjList[src].add(dest);
        adjList[dest].add(src); // Comment this line for directed graph
    }

    // DFS traversal from a given source
    void DFS(int startVertex) {
        boolean[] visited = new boolean[vertices];
        System.out.print("DFS traversal starting from vertex " + startVertex + ": ");
        DFSUtil(startVertex, visited);
        System.out.println();
    }

    // Recursive helper function for DFS
    private void DFSUtil(int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");

        for (int neighbor : adjList[vertex]) {
            if (!visited[neighbor]) {
                DFSUtil(neighbor, visited);
            }
        }
    }
}

// Main class
public class Ques25_DFS_Graph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices in graph: ");
        int vertices = sc.nextInt();

        Graph g = new Graph(vertices);

        System.out.print("Enter number of edges: ");
        int edges = sc.nextInt();

        System.out.println("Enter edges (source destination):");
        for (int i = 0; i < edges; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            g.addEdge(src, dest);
        }

        System.out.print("Enter starting vertex for DFS: ");
        int start = sc.nextInt();

        g.DFS(start);

        sc.close();
    }
}

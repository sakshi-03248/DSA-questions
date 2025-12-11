import java.util.*;

public class DFSGraph {
    private int vertices;
    private LinkedList<Integer> adj[];

    // Constructor
    DFSGraph(int v) {
        vertices = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add edge
    void addEdge(int src, int dest) {
        adj[src].add(dest);
        // For undirected graph, also add: adj[dest].add(src);
    }

    // DFS Helper function
    void DFSUtil(int node, boolean visited[]) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int next : adj[node]) {
            if (!visited[next]) {
                DFSUtil(next, visited);
            }
        }
    }

    // DFS function
    void DFS(int startNode) {
        boolean visited[] = new boolean[vertices];

        System.out.print("DFS Traversal: ");
        DFSUtil(startNode, visited);
        System.out.println();
    }

    // Main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        DFSGraph graph = new DFSGraph(v);

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        System.out.println("Enter edges (src dest):");
        for (int i = 0; i < e; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            graph.addEdge(src, dest);
        }

        System.out.print("Enter starting node for DFS: ");
        int start = sc.nextInt();

        graph.DFS(start);
        sc.close();
    }
}

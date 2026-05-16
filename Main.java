import java.util.List;

public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(true);

        graph.addEdge("Almaty", "Astana", 1200.0);
        graph.addEdge("Almaty", "Shymkent", 700.0);
        graph.addEdge("Shymkent", "Taraz", 180.0);
        graph.addEdge("Taraz", "Astana", 1100.0);
        graph.addEdge("Astana", "Kostanay", 700.0);
        graph.addEdge("Shymkent", "Aktobe", 1500.0);
        graph.addEdge("Kostanay", "Aktobe", 800.0);

        System.out.println("=== BFS Testing ===");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, "Almaty");

        String targetBfs = "Aktobe";
        Vertex<String> destBfs = graph.getVertex(targetBfs);

        if (bfs.hasPathTo(destBfs)) {
            List<Vertex<String>> path = bfs.pathTo(destBfs);
            System.out.println("The path by number of steps (BFS) from Almaty to " + targetBfs + ":");
            System.out.println(path);

        }

        System.out.println("\n=== Testing the DIJKSTRA ALGORITHM ===");

        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "Almaty");

        String targetDijkstra = "Aktobe";
        Vertex<String> destDijkstra = graph.getVertex(targetDijkstra);

        if (dijkstra.hasPathTo(destDijkstra)) {
            List<Vertex<String>> path = dijkstra.pathTo(destDijkstra);
            System.out.println("Shortest path with weights (Dijkstra) from Almaty to " + targetDijkstra + ":");
            System.out.println(path);
            System.out.println("Total cost of the journey (distance): " + dijkstra.getDistanceTo(targetDijkstra));
        }
    }
}

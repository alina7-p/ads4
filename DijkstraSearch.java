import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distances;

    public DijkstraSearch(WeightedGraph<V> graph, V startData) {
        super(graph.getVertex(startData));
        this.distances = new HashMap<>();

        if (this.source == null) {
            return;
        }

        dijkstra(graph);
    }

    private void dijkstra(WeightedGraph<V> graph) {
        for (Vertex<V> vertex : graph.getVertices().values()) {
            distances.put(vertex, Double.POSITIVE_INFINITY);
        }
        distances.put(source, 0.0);

        PriorityQueue<Vertex<V>> priorityQueue = new PriorityQueue<>(
                (v1, v2) -> Double.compare(distances.get(v1), distances.get(v2))
        );

        priorityQueue.add(source);

        while (!priorityQueue.isEmpty()) {
            Vertex<V> current = priorityQueue.poll();
            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();
                double newDist = distances.get(current) + weight;

                if (newDist < distances.get(neighbor)) {
                    priorityQueue.remove(neighbor);

                    distances.put(neighbor, newDist);
                    parentMap.put(neighbor, current);

                    priorityQueue.add(neighbor);
                }
            }
        }
    }

    public double getDistanceTo(V destinationData) {
        Vertex<V> dest = parentMap.keySet().stream()
                .filter(v -> v.getData().equals(destinationData))
                .findFirst().orElse(null);

        if (dest == null && source.getData().equals(destinationData)) return 0.0;
        return dest != null ? distances.get(dest) : Double.POSITIVE_INFINITY;
    }
}

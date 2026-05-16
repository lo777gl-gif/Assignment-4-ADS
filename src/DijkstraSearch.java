import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private final Map<V, Double> distTo;
    private final PriorityQueue<Node> pq;

    // Helper node strictly for PriorityQueue ordering
    private class Node implements Comparable<Node> {
        V vertexData;
        double distance;

        Node(V vertexData, double distance) {
            this.vertexData = vertexData;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    public DijkstraSearch(WeightedGraph<V> graph, V source) {
        super(source);
        distTo = new HashMap<>();
        pq = new PriorityQueue<>();

        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, V source) {
        distTo.put(source, 0.0);
        pq.add(new Node(source, 0.0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            V v = current.vertexData;

            if (marked.contains(v)) continue;
            marked.add(v);

            Vertex<V> vertexObj = graph.getVertex(v);

            if (vertexObj != null) {
                // Loop through both keys(vertex) and values(weight) together via entrySet
                for (Map.Entry<Vertex<V>, Double> entry : vertexObj.getAdjacentVertices().entrySet()) {
                    V w = entry.getKey().getData();
                    double weight = entry.getValue();

                    if (!marked.contains(w)) {
                        double newDist = distTo.get(v) + weight;

                        // Relaxation
                        if (newDist < distTo.getOrDefault(w, Double.POSITIVE_INFINITY)) {
                            distTo.put(w, newDist);
                            edgeTo.put(w, v);
                            pq.add(new Node(w, newDist));
                        }
                    }
                }
            }
        }
    }
}
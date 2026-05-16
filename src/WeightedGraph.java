import java.util.HashMap;
import java.util.Map;

public class WeightedGraph<V> {
    private final boolean undirected;
    private final Map<V, Vertex<V>> vertices = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public void addEdge(V source, V dest, double weight) {
        // Ensure both vertices exist in our graph map
        addVertex(source);
        addVertex(dest);

        // Fetch objects and connect them
        Vertex<V> vSource = vertices.get(source);
        Vertex<V> vDest = vertices.get(dest);

        vSource.addAdjacentVertex(vDest, weight);

        if (undirected) {
            vDest.addAdjacentVertex(vSource, weight);
        }
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }
}
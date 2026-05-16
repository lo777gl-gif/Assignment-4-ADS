import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(WeightedGraph<V> graph, V source) {
        super(source);
        bfs(graph, source);
    }

    private void bfs(WeightedGraph<V> graph, V current) {
        marked.add(current);
        Queue<V> queue = new LinkedList<>();
        queue.add(current);

        while (!queue.isEmpty()) {
            V v = queue.poll();
            Vertex<V> vertexObj = graph.getVertex(v);

            if (vertexObj != null) {
                // Loop through keys (Vertex destinations) of the adjacency map
                for (Vertex<V> w : vertexObj.getAdjacentVertices().keySet()) {
                    V neighborData = w.getData();

                    if (!marked.contains(neighborData)) {
                        marked.add(neighborData);
                        edgeTo.put(neighborData, v);
                        queue.add(neighborData);
                    }
                }
            }
        }
    }
}
public class DepthFirstSearch<V> extends Search<V> {

    public DepthFirstSearch(WeightedGraph<V> graph, V source) {
        super(source);
        dfs(graph, source);
    }

    private void dfs(WeightedGraph<V> graph, V v) {
        marked.add(v);
        Vertex<V> vertexObj = graph.getVertex(v);

        if (vertexObj != null) {
            for (Vertex<V> w : vertexObj.getAdjacentVertices().keySet()) {
                V neighborData = w.getData();

                if (!marked.contains(neighborData)) {
                    edgeTo.put(neighborData, v);
                    dfs(graph, neighborData);
                }
            }
        }
    }
}
package robotsim;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DefaultDirectedGraph;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;

import java.util.*;

public class GraphPathFinderJGraphT implements FactoryPathFinder {
    private final Graph <Position, DefaultEdge> graph;
    private final Factory factory;
    private final int width;
    private final int height;

    public GraphPathFinderJGraphT(Factory factory, int width, int height) {
        this.factory = factory;
        this.width = width;
        this.height = height;
        this.graph = new DefaultDirectedGraph<>(DefaultEdge.class);
        buildGraph();
    }

    private void buildGraph() {
    	System.out.println("Création du graphe...");
    	int vertexCount = 0;
    	for (int y = 0; y < height; y++) {
    	    for (int x = 0; x < width; x++) {
    	        Position pos = new Position(x, y);
    	        if (!factory.isObstacle(pos)) {
    	            graph.addVertex(pos);
    	            vertexCount++;
    	        }
    	    }
    	}
    	System.out.println("Sommets ajoutés : " + vertexCount);

        for (Position pos : graph.vertexSet()) {
            int x = pos.getX(), y = pos.getY();

            addEdgeIfFree(pos, new Position(x + 1, y));
            addEdgeIfFree(pos, new Position(x - 1, y));
            addEdgeIfFree(pos, new Position(x, y + 1));
            addEdgeIfFree(pos, new Position(x, y - 1));
        }
    }

    private void addEdgeIfFree(Position from, Position to) {
        if (to.getX() >= 0 && to.getX() < width && to.getY() >= 0 && to.getY() < height) {
            if (graph.containsVertex(to)) {
                graph.addEdge(from, to);
            }
        }
    }

    @Override
    public List<Position> findPath(Component source, Component target) {
    	Position sourcePos=source.getPosition();
    	Position targetPos=target.getPosition();
        if (!graph.containsVertex(sourcePos) || !graph.containsVertex(targetPos)) {
            return Collections.emptyList();
        }

        DijkstraShortestPath<Position, DefaultEdge> dijkstra = new DijkstraShortestPath<>(graph);
        var path = dijkstra.getPath(sourcePos, targetPos);

        if (path == null) return Collections.emptyList();
        return path.getVertexList();
    }
    
    public boolean containsPosition(Position pos) {
        return graph.containsVertex(pos);
    }

	
}

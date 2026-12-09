package robotsim;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.GraphPath;

import java.util.*;

public class DijkstraPathFinder implements FactoryPathFinder {

    private Graph<Position, DefaultEdge> graph;

    public DijkstraPathFinder(int width, int height, Set<Position> obstacles) {
        graph = new SimpleGraph<>(DefaultEdge.class);

        // Step 1: Add all valid (non-obstacle) positions
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Position pos = new Position(x, y);
                if (!obstacles.contains(pos)) {
                    graph.addVertex(pos);
                }
            }
        }

        // Step 2: Connect adjacent positions
        for (Position pos : graph.vertexSet()) {
            for (Position neighbor : getNeighbors(pos)) {
                if (graph.containsVertex(neighbor)) {
                    graph.addEdge(pos, neighbor);
                }
            }
        }
    }

    @Override
    public List<Position> findPath(Component source, Component target) {
        Position start = source.getPosition();
        Position end = target.getPosition();

        DijkstraShortestPath<Position, DefaultEdge> dijkstra =
                new DijkstraShortestPath<>(graph);

        GraphPath<Position, DefaultEdge> path = dijkstra.getPath(start, end);
        if (path == null) return Collections.emptyList();
        return path.getVertexList();
    }

    private List<Position> getNeighbors(Position pos) {
        int x = pos.getX();
        int y = pos.getY();
        return Arrays.asList(
            new Position(x + 1, y),
            new Position(x - 1, y),
            new Position(x, y + 1),
            new Position(x, y - 1)
        );
    }
}

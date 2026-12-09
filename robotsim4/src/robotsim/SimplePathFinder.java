package robotsim;

import java.util.ArrayList;
import java.util.List;

public class SimplePathFinder implements FactoryPathFinder {
	@Override
    public List<Position> findPath(Component source, Component target) {
        List<Position> path = new ArrayList<>();
        Position start = source.getPosition();
        Position end =  target.getPosition();

        // Simple straight-line movement (no obstacles)
        int x = start.getX();
        int y = start.getY();
        int dx = Integer.compare(end.getX(), x);
        int dy = Integer.compare(end.getY(), y);

        while (x != end.getX() || y != end.getY()) {
            if (x != end.getX()) x += dx;
            else if (y != end.getY()) y += dy;
            path.add(new Position(x, y));
        }

        return path;
    }
}



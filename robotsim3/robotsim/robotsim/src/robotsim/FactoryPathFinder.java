package robotsim;

import java.util.List;

public interface FactoryPathFinder {
    List<Position> findPath(Component source, Component target);
}

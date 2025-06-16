package shape;

import java.util.HashSet;
import java.util.Set;

import fr.tp.inf112.projects.canvas.model.Point;
import fr.tp.inf112.projects.canvas.model.PolygonShape;

public class MyPolygonShape implements PolygonShape {

	private Set<Point> points;

    public MyPolygonShape() {
        this.points = new HashSet<>();
    }

    public MyPolygonShape(Set<Point> initialPoints) {
        this.points = new HashSet<>(initialPoints);
    }

    @Override
    public Set<Point> getPoints() {
        return new HashSet<>(points); 
    }

   
    public void addPoint(Point p) {
        points.add(p);
    }

    public void removePoint(Point p) {
        points.remove(p);
    }

  
    public void clear() {
        points.clear();
    }

}

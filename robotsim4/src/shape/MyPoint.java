package shape;

import fr.tp.inf112.projects.canvas.model.Point;

public class MyPoint implements Point {

    private final int x;
    private final int y;

    public MyPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int getxCoordinate() {
        return x;
    }

    @Override
    public int getyCoordinate() {
        return y;
    }

    @Override
    public int compareTo(Point o) {
        if (this.x != o.getxCoordinate()) {
            return Integer.compare(this.x, o.getxCoordinate());
        }
        return Integer.compare(this.y, o.getyCoordinate());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Point)) return false;
        Point other = (Point) obj;
        return this.x == other.getxCoordinate() && this.y == other.getyCoordinate();
    }

    @Override
    public int hashCode() {
        return 31 * x + y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

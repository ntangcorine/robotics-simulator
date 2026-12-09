package robotsim;

import java.util.ArrayList;
import java.util.List;

import fr.tp.inf112.projects.canvas.model.*;
import shape.MyRectangleShape;

public class Room extends Component implements RectangleShape, Figure {
    private Integer id;
    private String type;
    private List<Door> doors;

    public Room(int x, int y, String name, int w, int h, Integer id, String type) {
        super(x, y, name, w, h);
        this.id = id;
        this.type = type;
        this.doors = new ArrayList<>();
    }
    public Integer getid() {
        return this.id;
    }

    public void addDoor(Door door) {
        if (!doors.contains(door)) {
            doors.add(door);
        }
    }

    public List<Door> getDoors() {
        return doors;
    }

    public boolean hasDoors() {
        return !doors.isEmpty();
    }

    public Integer getId() { return id; }

    public String getType() { return type; }

    @Override
    public String toString() {
        return "Je suis la chambre " + getId() + " et je suis une chambre de type " + getType();
    }

    @Override
    public Shape getShape() {
        return new MyRectangleShape(getWidth(), getHeight());
    }
}

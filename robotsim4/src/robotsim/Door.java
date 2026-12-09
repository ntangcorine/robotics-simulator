package robotsim;

import java.util.ArrayList;
import java.util.List;

import fr.tp.inf112.projects.canvas.model.*;
import shape.MyRectangleShape;

public class Door extends Component implements RectangleShape, Figure {
    private Integer id;
    private List<Room> connectedRooms;

    public Door(int x, int y, String name, int w, int h, Integer id, List<Room> connectedRooms) {
        super(x, y, name, w, h);
        this.id = id;
        this.connectedRooms = connectedRooms;

        // Register this door with all rooms
        for (Room room : connectedRooms) {
            room.addDoor(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public List<Room> getConnectedRooms() {
        return connectedRooms;
    }

    @Override
    public String toString() {
        return "Je suis la porte " + getId() + " et je relie les chambres " + getConnectedRooms();
    }

    @Override
    public Shape getShape() {
        return new MyRectangleShape(getWidth(), getHeight());
    }
}

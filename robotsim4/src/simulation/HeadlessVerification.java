package simulation;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import fr.tp.inf112.projects.canvas.controller.Observer;
import robotsim.Chargingstation;
import robotsim.Conveyor;
import robotsim.Factory;
import robotsim.GraphPathFinderJGraphT;
import robotsim.MyColor;
import robotsim.MyStroke;
import robotsim.MyStyle;
import robotsim.Position;
import robotsim.ProductionArea;
import robotsim.Productionmachine;
import robotsim.Robot;
import robotsim.Room;

public class HeadlessVerification {

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Verification failed: " + message);
        }
    }

    public static void main(String[] args) {
        ArrayList<Robot> robots = new ArrayList<>();
        ArrayList<Room> rooms = new ArrayList<>();
        ArrayList<Productionmachine> machines = new ArrayList<>();
        ArrayList<ProductionArea> areas = new ArrayList<>();
        ArrayList<Chargingstation> stations = new ArrayList<>();
        ArrayList<Conveyor> conveyors = new ArrayList<>();
        Set<Observer> observers = new HashSet<>();

        Factory factory = new Factory(0, 0, "headless-factory", 20, 20,
                robots, rooms, machines, areas, stations, conveyors, observers);

        // Build pathfinder on obstacle-free 20x20 grid (matching SimulatorApplication setup)
        GraphPathFinderJGraphT pathFinder = new GraphPathFinderJGraphT(factory, 20, 20);
        require(pathFinder.containsPosition(new Position(1, 1)), "Start position must be in 20x20 graph");
        require(!pathFinder.containsPosition(new Position(25, 25)), "Out-of-bounds position must not be in 20x20 graph");

        Room room1 = new Room(0, 0, "ProdRoom", 10, 10, 1, "Production");
        Room roomDup = new Room(10, 0, "DupRoom", 10, 10, 1, "Production");
        require(factory.addRoom(room1), "First room should be added");
        require(!factory.addRoom(roomDup), "Duplicate room id should be rejected");

        Chargingstation cs1 = new Chargingstation(6, 4, "Charge-1", 2, 2, 100, true);
        Chargingstation cs2 = new Chargingstation(12, 4, "Charge-2", 2, 2, 80, false);
        Chargingstation csDup = new Chargingstation(14, 4, "Charge-1", 2, 2, 50, true);
        require(factory.addChargStat(cs1), "First charging station should be added");
        require(factory.addChargStat(cs2), "Second distinct charging station should be added");
        require(!factory.addChargStat(csDup), "Duplicate charging station name should be rejected");
        require(cs1.getCapacity() == 100 && cs1.getStatus(), "Charging station 1 capacity/status mismatch");
        require(cs2.getCapacity() == 80 && !cs2.getStatus(), "Charging station 2 capacity/status mismatch");

        Conveyor cv1 = new Conveyor(2, 8, "Conv-1", 1, 1, 10, true);
        Conveyor cv2 = new Conveyor(3, 8, "Conv-2", 1, 1, 10, true);
        require(factory.addConveyor(cv1), "First conveyor should be added");
        require(factory.addConveyor(cv2), "Second distinct conveyor should be added");

        MyColor blue = new MyColor(0, 0, 255);
        MyStyle style = new MyStyle(blue, new MyStroke(2, blue));
        Robot robot = new Robot(1, 1, "Robot-1", 1, 1, 1, room1, style);
        Robot robotDup = new Robot(2, 2, "Robot-1", 1, 1, 1, room1, style);
        require(factory.addRobot(robot), "First robot should be added");
        require(!factory.addRobot(robotDup), "Duplicate robot name should be rejected");

        List<Position> path = pathFinder.findPath(robot, cs1);
        require(!path.isEmpty(), "Path from (1,1) to Charge-1 (6,4) must be nonempty");
        require(path.get(0).equals(new Position(1, 1)), "Path must start at robot position");
        require(path.get(path.size() - 1).equals(cs1.getPosition()), "Path must end at charging station");

        robot.setPathFinder(pathFinder);
        robot.move(cs1);
        for (int step = 0; step < path.size(); step++) {
            factory.simulate();
            require(robot.getxCoordinate() >= 0 && robot.getxCoordinate() < 20, "Robot X stayed within bounds");
            require(robot.getyCoordinate() >= 0 && robot.getyCoordinate() < 20, "Robot Y stayed within bounds");
        }
        require(robot.getxCoordinate() == cs1.getxCoordinate() && robot.getyCoordinate() == cs1.getyCoordinate(),
                "Robot must reach Charge-1 after following path");

        System.out.println("HeadlessVerification PASSED: path_length=" + path.size()
                + ", final_pos=(" + robot.getxCoordinate() + "," + robot.getyCoordinate() + ")");
    }
}

package simulation;
import robotsim.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

import java.util.Set;

import fr.tp.inf112.projects.canvas.controller.*;

public class SimulatorApplication {

	public static void main(String[] args)  {
		Productionmachine pm1 = new Productionmachine(4, 3, "Machine 1",2, 2, 50, true );
		Productionmachine pm2 = new Productionmachine(20, 3, "Machine 2", 2, 2,50, true);

		ProductionArea pa1 = new ProductionArea(4, 7, 4, 3, "ProdArea A", 50, true);
		ProductionArea pa2 = new ProductionArea(9, 7, 4, 3,"ProdArea B", 50, true);
		ProductionArea pa3 = new ProductionArea(11, 4, 2,2, "ProdArea C", 50, true);
		ProductionArea pa4 = new ProductionArea(14, 4, 2, 2, "ProdArea D",50, true );

		Conveyor cv = new Conveyor(35, 25, "Conv1", 1, 2,10, true);

		Chargingstation cs = new Chargingstation(14, 19, "Charge 1",2, 2, 100, true);

		Room room1 = new Room(3, 1, "Room Prod 1",  12, 12,1, "Production");
		Room room2 = new Room(19, 1, "Room Prod 2", 12, 12,2, "Production");
		Room room3 = new Room(13, 17, "Room Recharge", 12, 12, 3, "Energy");
		
		// Create doors connecting rooms
		ArrayList<Room> door1Rooms = new ArrayList<>(Arrays.asList(room1));
		Door door1 = new Door(2, 2, "Door 1", 1, 5, 1, door1Rooms);

		ArrayList<Room> door2Rooms = new ArrayList<>(Arrays.asList(room2));
		Door door2 = new Door(18, 2, "Door 2", 1, 5, 2, door2Rooms);
		
		ArrayList<Room> door3Rooms = new ArrayList<>(Arrays.asList(room3));
		Door door3 = new Door(12, 18, "Door 3", 1, 5, 3, door3Rooms);

		
		MyColor blue = new MyColor(0, 0, 255);
		MyStroke stroke = new MyStroke(2, blue);
		MyStyle robotStyle = new MyStyle(blue, stroke);
		
		MyColor green = new MyColor(0, 255, 0); 
		MyStroke stroke1 = new MyStroke(2, green);
		MyStyle robotStyle1 = new MyStyle(green, stroke);
		
		MyColor red = new MyColor(255, 0, 0); 
		MyStroke stroke2 = new MyStroke(2, red);
		MyStyle robotStyle2 = new MyStyle(red, stroke2);
		
		MyColor gray = new MyColor(128, 128, 128);
		MyStroke stroke3 = new MyStroke(2, gray);
		MyStyle robotStyle3 = new MyStyle(gray, stroke3);

		Robot myRobot= new Robot(1,14,"Robot 1.1",1,1,3,room1, robotStyle);
		Robot myRobot1= new Robot(1,26,"Robot 2.1",1,1,1,room2, robotStyle1);
		Robot myRobot2= new Robot(1,22,"Robot 1.2",1, 1,1,room1,robotStyle3);
		Robot myRobot3= new Robot(1,18,"Robot 2.2",1,1,3,room2, robotStyle2);
		
		
		Set<Observer> l = new HashSet<>();
		ArrayList<Robot> robotlist = new ArrayList<Robot>();
		ArrayList<Room> roomlist = new ArrayList<Room>();
		ArrayList<Productionmachine> pmlist = new ArrayList<Productionmachine>();
		ArrayList<ProductionArea> palist = new ArrayList<ProductionArea>();
		ArrayList<Chargingstation> cslist = new ArrayList<Chargingstation>();
		ArrayList<Conveyor> cvlist = new ArrayList<Conveyor>();
		Factory myfact= new Factory(0,0,"myfact1",50,50,robotlist, roomlist,pmlist,palist,cslist,cvlist,l);
		FactoryPathFinder pathFinder = new GraphPathFinderJGraphT(myfact, 20,20);
		
		myfact.addProdmach(pm1);
		myfact.addProdmach(pm2);
		
		myfact.addProdArea(pa1);
		myfact.addProdArea(pa2);
		
		myfact.addChargStat(cs);
		
		myfact.addConveyor(cv);
		
		myfact.addRoom(room2);
		myfact.addRoom(room1);
		myfact.addRoom(room3);
		
		myfact.addComponent(pm1);
		myfact.addComponent(pm2);
		myfact.addComponent(cs);
		myfact.addComponent(cv);
		
		myfact.addComponent(door1);
		myfact.addComponent(door2);
		myfact.addComponent(door3);

		
		myRobot.setPathFinder(pathFinder);
		myRobot1.setPathFinder(pathFinder);
		myRobot2.setPathFinder(pathFinder);
		myRobot3.setPathFinder(pathFinder);
		
		myfact.addRobot(myRobot);
		myfact.addRobot(myRobot1);
		myfact.addRobot(myRobot2);
		myfact.addRobot(myRobot3);
		myRobot.move(pm1);
		myRobot1.move(pm2);
		myRobot2.move(cv);
		myRobot3.move(cs);
		FactoryViewer view1 = new FactoryViewer(myfact);
		view1.getViewer().setVisible(true);

		

		
	}
}

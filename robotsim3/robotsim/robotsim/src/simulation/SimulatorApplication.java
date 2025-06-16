package simulation;
import robotsim.*;


import java.util.ArrayList;
import java.util.HashSet;

import java.util.Set;

import fr.tp.inf112.projects.canvas.controller.*;

public class SimulatorApplication {

	public static void main(String[] args)  {
		Productionmachine pm1 = new Productionmachine(2, 2, "Machine 1",1, 1, 50, true );
		Productionmachine pm2 = new Productionmachine(11, 2, "Machine 2", 1, 1,50, true);

		ProductionArea pa1 = new ProductionArea(2, 4, 2, 1, "ProdArea A", 50, true);
		ProductionArea pa2 = new ProductionArea(5, 4, 2, 1,"ProdArea B", 50, true);
		ProductionArea pa3 = new ProductionArea(11, 4, 1,2, "ProdArea C", 50, true);
		ProductionArea pa4 = new ProductionArea(14, 4, 1, 2, "ProdArea D",50, true );

		Conveyor cv = new Conveyor(9, 3, "Conv1", 1, 1,10, true);

		Chargingstation cs = new Chargingstation(6, 11, "Charge 1",1, 1, 100, true);

		Room room1 = new Room(1, 1, "Room Prod 1",  8, 6,1, "Production");
		Room room2 = new Room(10, 1, "Room Prod 2", 8, 6,2, "Production");
		Room room3 = new Room(5, 10, "Room Recharge", 5, 4, 3, "Energy");
		
		MyColor blue = new MyColor(0, 0, 255);
		MyStroke stroke = new MyStroke(2, blue);
		MyStyle robotStyle = new MyStyle(blue, stroke);
		
		MyColor green = new MyColor(0, 255, 0); 
		MyStroke stroke1 = new MyStroke(2, green);
		MyStyle robotStyle1 = new MyStyle(green, stroke);

		Robot myRobot= new Robot(1,1,"Robot 1.1",2,2,1,room1, robotStyle);
		Robot myRobot1= new Robot(16,4,"Robot 2.1",1,2,1,room2, robotStyle1);
		Robot myRobot2= new Robot(13,4,"Robot 1.2",1, 2,1,room1, robotStyle);
		Robot myRobot3= new Robot(7,4,"Robot 2.2",1,2,1,room2, robotStyle1);
		
		
		Set<Observer> l = new HashSet<>();
		ArrayList<Robot> robotlist = new ArrayList<Robot>();
		ArrayList<Room> roomlist = new ArrayList<Room>();
		ArrayList<Productionmachine> pmlist = new ArrayList<Productionmachine>();
		ArrayList<ProductionArea> palist = new ArrayList<ProductionArea>();
		ArrayList<Chargingstation> cslist = new ArrayList<Chargingstation>();
		ArrayList<Conveyor> cvlist = new ArrayList<Conveyor>();
		Factory myfact= new Factory(0,0,"myfact1",20,20,robotlist, roomlist,pmlist,palist,cslist,cvlist,l);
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
		myRobot3.move(cs);
		FactoryViewer view1 = new FactoryViewer(myfact);
		view1.getViewer().setVisible(true);

		

		
	}
}

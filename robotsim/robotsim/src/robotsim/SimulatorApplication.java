package robotsim;
import fr.tp.inf112.projects.canvas.view.CanvasViewer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import fr.tp.inf112.projects.canvas.model.Canvas;
import fr.tp.inf112.projects.canvas.view.CanvasViewer;
import fr.tp.inf112.projects.canvas.model.*; 
import fr.tp.inf112.projects.canvas.controller.*;// A

public class SimulatorApplication {

	public static void main(String[] args)  {
		Productionmachine pm1=new Productionmachine(3,5,"Machine 1",50,true,1, 1 );
		Productionmachine pm2=new Productionmachine(10,5,"Machine 2",50,true,1, 1 );
		ProductionArea pa1 = new ProductionArea(2,4,"Area 1",50,true,3, 3);
		ProductionArea pa2 = new ProductionArea(9,4,"Area 2",50,true,3, 3);
		
		Chargingstation cs = new Chargingstation(16, 4, "Charging station",50, true, 1,2);
		Room room1=new Room(1, 3,"Production room1",1, "assembling", 5, 6);
		Room room2=new Room(8, 3,"Production room2", 2, "assembling",5,6);
		Room room3=new Room(15, 3,"Charging room", 3, "assembling",3,4);
		
		MyColor blue = new MyColor(0, 0, 255);
		MyStroke stroke = new MyStroke(2, blue);
		MyStyle robotStyle = new MyStyle(blue, stroke);
		Robot myRobot= new Robot(1,1,"Robot 1.1",5,room1,2,1, robotStyle);
		Robot myRobot1= new Robot(1,4,"Robot 2.1",5,room2,2,1, robotStyle);
		Robot myRobot2= new Robot(13,4,"Robot 1.2",5, room1,2,1, robotStyle);
		Robot myRobot3= new Robot(7,4,"Robot 2.2",5,room2,2,1, robotStyle);
		
		
		Set<Observer> l=new HashSet<>();
		ArrayList<Robot> robotlist=new ArrayList<Robot>();
		ArrayList<Room> roomlist=new ArrayList<Room>();
		ArrayList<Productionmachine> pmlist=new ArrayList<Productionmachine>();
		ArrayList<ProductionArea> palist=new ArrayList<ProductionArea>();
		ArrayList<Chargingstation> cslist=new ArrayList<Chargingstation>();
		Factory myfact= new Factory(0,0,"myfact1",robotlist, roomlist,pmlist,palist,cslist,20,20,l);
		myfact.addProdmach(pm1);
		myfact.addProdmach(pm2);
		myfact.addProdArea(pa1);
		myfact.addProdArea(pa2);
		myfact.addChargStat(cs);
		myfact.addRoom(room2);
		myfact.addRoom(room1);
		myfact.addRoom(room3);
		//myfact.addRobot(myRobot3);
		//myfact.addRobot(myRobot1);
		myfact.addRobot(myRobot);
		myfact.addComponent(myRobot);
		myfact.addComponent(pm1);
		myfact.addComponent(pm2);
		myfact.addComponent(cs);
		myRobot.move(pm1);
		myRobot.move(pm2);
		myRobot.move(cs);
		
		FactoryViewer view = new FactoryViewer(myfact);
		

		
	}
}

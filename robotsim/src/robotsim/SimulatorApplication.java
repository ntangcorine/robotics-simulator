package robotsim;
import fr.tp.inf112.projects.canvas.view.CanvasViewer;
import java.util.ArrayList;

import fr.tp.inf112.projects.canvas.model.Canvas;
import fr.tp.inf112.projects.canvas.view.CanvasViewer;
import fr.tp.inf112.projects.canvas.model.*; // A

public class SimulatorApplication {

	public static void main(String[] args)  {
		Productionmachine pm1=new Productionmachine(3,4,"chief",50,true, 2,2 );
		room room1=new room(4, 5,"room1",1, "assembling", 5,5);
		room room2=new room(7, 5,"room2", 2, "assembling",5,5);
		room room3=new room(8, 7,"room3", 2, "assembling",5,5);
		Robot myRobot= new Robot(3,4,"Robot 1.1",5,room1,3,4);
		Robot myRobot1= new Robot(9,4,"Robot 2.1",5,room2,3,4);
		Robot myRobot2= new Robot(13,4,"Robot 1.2",5, room1,3,4);
		Robot myRobot3= new Robot(30,4,"Robot 2.2",5,room2,3,4);
		
		ArrayList<Robot> robotlist=new ArrayList<Robot>();
		ArrayList<room> roomlist=new ArrayList<room>();
		ArrayList<Productionmachine> pmlist=new ArrayList<Productionmachine>();
		Factory myfact= new Factory(0,0,"myfact1",robotlist, roomlist,pmlist,10,20);
		System.out.println(myfact.addRobot(myRobot2));
		myfact.addProdmach(pm1);
		myfact.addRoom(room2);
		myfact.addRoom(room1);
		myfact.addRoom(room3);
		myfact.addRobot(myRobot3);
		myfact.addRobot(myRobot1);
		myfact.addRobot(myRobot);
		
		CanvasViewer mycanvas=new CanvasViewer(myfact);
		
	}
}

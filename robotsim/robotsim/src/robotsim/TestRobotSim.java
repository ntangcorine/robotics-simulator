package robotsim;
import java.util.ArrayList;
public class TestRobotSim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Productionmachine pm1=new Productionmachine(3,4,"chief",50,true, 2,2 );
		Room room1=new Room(4, 5,"room1",1, "assembling", 5,5);
		Room room2=new Room(7, 5,"room2", 2, "assembling",5,5);
		Room room3=new Room(8, 7,"room3", 2, "assembling",5,5);
		MyColor blue = new MyColor(0, 0, 255);
		MyStroke stroke = new MyStroke(2, blue);
		MyStyle robotStyle = new MyStyle(blue, stroke);
		Robot myRobot= new Robot(3,4,"Robot 1.1",5,room1,3,4, robotStyle);
		Robot myRobot1= new Robot(9,4,"Robot 2.1",5,room2,3,4, robotStyle);
		Robot myRobot2= new Robot(13,4,"Robot 1.2",5, room1,3,4, robotStyle);
		Robot myRobot3= new Robot(30,4,"Robot 2.2",5,room2,3,4, robotStyle);
		Chargingstation cs =new Chargingstation(14, 3, "C1",50, true, 2,3);
		
		ArrayList<Robot> robotlist=new ArrayList<Robot>();
		ArrayList<Room> roomlist=new ArrayList<Room>();
		ArrayList<Productionmachine> pmlist=new ArrayList<Productionmachine>();
		ArrayList<ProductionArea> palist=new ArrayList<ProductionArea>();
		ArrayList<Chargingstation> cslist=new ArrayList<Chargingstation>();
		
		Factory myfact= new Factory(0,0,"myfact1",robotlist, roomlist,pmlist,palist,cslist,10,20, null);
		System.out.println(myfact.addRobot(myRobot2));
		myfact.addProdmach(pm1);
		myfact.addRoom(room2);
		myfact.addRoom(room1);
		myfact.addRoom(room3);
		myfact.addRobot(myRobot2);
		myfact.addRobot(myRobot3);
		myfact.addRobot(myRobot1);
		myfact.addRobot(myRobot);
		System.out.println(myfact.toString());
		//System.out.println(robotlist.size());

	}

}

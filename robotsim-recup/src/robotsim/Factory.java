package robotsim;
import java.util.Set;
import java.util.HashSet;

import java.util.ArrayList;
import java.util.Collection;

import fr.tp.inf112.projects.canvas.controller.Observable;
import fr.tp.inf112.projects.canvas.controller.Observer;
import fr.tp.inf112.projects.canvas.model.Canvas;
import fr.tp.inf112.projects.canvas.model.Color;
import fr.tp.inf112.projects.canvas.model.Figure;
//import fr.tp.inf112.projects.canvas.model.RectangleShape;
import fr.tp.inf112.projects.canvas.model.Stroke;

public class Factory extends component implements Canvas, Observable{
	private final int height;
	private final int width;
	private ArrayList<room> rooms;
	private ArrayList<Robot> robotlist;
	private ArrayList<Productionmachine> pmlist;
	private Set<Observer> list_obs;
	
	public Factory(int x, int y, String name, ArrayList<Robot> r, ArrayList<room> rooms,ArrayList<Productionmachine> pmlist, int h, int w, Set<Observer> Obs) {
		super(x, y, name);
		this.robotlist=r;
		this.rooms=rooms;
		this.pmlist=pmlist;
		this.height=h;
		this.width=w;
		this.list_obs=Obs;
	}
	
	public ArrayList<room> getrooms() {	return rooms;}
		private boolean checkRobotName(Robot robtest) {
	    if (robtest == null || robtest.getName() == null) {
	        return false;
	    }
	        
	    if (robotlist.isEmpty()) { 
	        return true;
	    }
	    
	    // Check for duplicate names
	    for (Robot robot : robotlist) {
	        if (robtest.getName().equalsIgnoreCase(robot.getName())) {
	            return false; // Name already exists
	        }
	    }
	    return true; // Name is unique
	}
	
	public boolean addRobot(Robot robot_to_add){
		boolean val=checkRobotName(robot_to_add);
		if(val==true){
			this.robotlist.add(new Robot(robot_to_add.getxCoordinate(),robot_to_add.getyCoordinate(), robot_to_add.getName(), robot_to_add.getSpeed(), robot_to_add.getChambre(),robot_to_add.getWidth(),robot_to_add.getHeight()));
			return val;
		}
		else {
			return val;
		}}
	
	private boolean checkRoomid(room chambre){
	    for (room ch : rooms) {
	        if (chambre.getid().equals(ch.getid())) {
	            return false;  // 
	        }
	    }
	    return true;  }// 
	

	public boolean addRoom(room name){
		boolean val=checkRoomid(name);
		if(val==true){
			this.rooms.add(new room(name.getxCoordinate(),name.getyCoordinate(),name.getName(), name.getid(), name.gettype(), name.getHeight(), name.getWidth()));
			return val;
		}
		else {
			return val;
		}}
	
	private boolean checkPmid(Productionmachine pm){
	    for (Productionmachine ch : pmlist) {
	        if (pm.getName().equals(ch.getName())) {
	            return false;  // 
	        }
	    }
	    return true;  }// 
	
	public boolean addProdmach(Productionmachine pm){
		boolean val=checkPmid(pm);
		if(val==true){
			this.pmlist.add(new Productionmachine(pm.getxCoordinate(),pm.getyCoordinate(),pm.getName(), pm.getcapacity(), pm.getstatus(), pm.getHeight(),pm.getWidth() ));
			return val;
		}
		else {
			return val;
		}}
	
	public ArrayList<String> getrobotlist() {
	    final ArrayList<String> l = new ArrayList<>();  // Initialize the ArrayList
	    for (Robot robot : robotlist) {
	        l.add(robot.getName());  // Assuming the Robot class has a getName() method
	    }
	    return l;
	}
	
	public ArrayList<Integer> getroomlist() {
	    final ArrayList<Integer> l = new ArrayList<>(); 
	    for (room room : rooms) {
	        l.add(room.getid()); 
	    }
	    return l;
	}
	
	public void printToConsole(){
		System.out.println(getName());
		System.out.println(robotlist);
		
	}

	public Set<Observer> getObs() {
		return list_obs;
	}
	
	public void setObs(Set<Observer> l) {
		this.list_obs=l;
	};
	

	@Override
	public String toString() {
		return "Je suis l'usine " + getName() + ". Je contiens les robots "+ getrobotlist()+" et les pièces "+getroomlist();
	}
	@Override
	public int getWidth(){return width;
    };
    
    @Override
	public int getHeight(){return height;
    };
	
    public Collection<Figure> getFigures() {
        Collection<Figure> components = new ArrayList<>();
        components.addAll(rooms); 
        components.addAll(robotlist);
        components.addAll(pmlist);
        return components;
    }

	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setId(String id) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void behave() {
	}
	
	public void simulate() {
	    for (Robot rob : robotlist) {
	        rob.behave();
	    }
	    for (Productionmachine pm : pmlist) {
	        pm.behave();
	    }
	}

	@Override
	public boolean addObserver(Observer observer) {
		this.list_obs.add(observer);
		setObs(list_obs);
		return false;
	}

	@Override
	public boolean removeObserver(Observer observer) {
		this.list_obs.remove(observer);
		setObs(list_obs);
		// TODO Auto-generated method stub
		return false;
	}


	
}

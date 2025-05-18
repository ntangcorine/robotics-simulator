package robotsim;
import java.util.Set;
import java.util.HashSet;

import java.util.ArrayList;
import java.util.Collection;


import fr.tp.inf112.projects.canvas.controller.*;
 import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.view.*;


public class Factory extends Component implements Canvas, Observable{
	private final int height;
	private final int width;
	private ArrayList<Room> rooms;
	private ArrayList<Robot> robotlist;
	private ArrayList<Productionmachine> pmlist;
	private ArrayList<ProductionArea> palist;
	private ArrayList<Chargingstation> cslist;
	private Set<Observer> list_obs;
	private ArrayList<Component> list_comp;
    private boolean isSimulationStarted;
	
	public Factory(int x, int y, String name, ArrayList<Robot> r, ArrayList<Room> rooms,ArrayList<Productionmachine> pmlist,ArrayList<ProductionArea> palist,ArrayList<Chargingstation> cslist, int h, int w, Set<Observer> Obs) {
		super(x, y, name);
		this.robotlist = r;
		this.rooms = rooms;
		this.pmlist = pmlist;
		this.palist = palist;
		this.cslist = cslist;
		this.height = h;
		this.width = w;
		this.list_obs = Obs;
		this.list_comp = new ArrayList<>();
	}
	public ArrayList<Room> getrooms() {	return rooms;}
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
			this.robotlist.add(new Robot(robot_to_add.getxCoordinate(),robot_to_add.getyCoordinate(), robot_to_add.getName(), robot_to_add.getSpeed(), robot_to_add.getChambre(),robot_to_add.getWidth(),robot_to_add.getHeight(), robot_to_add.getStyle()));
			return val;
		}
		else {
			return val;
		}}
	
	private boolean checkRoomid(Room chambre){
	    for (Room ch : rooms) {
	        if (chambre.getid().equals(ch.getid())) {
	            return false;  // 
	        }
	    }
	    return true;  }// 
	

	public boolean addRoom(Room name){
		boolean val=checkRoomid(name);
		if(val==true){
			this.rooms.add(new Room(name.getxCoordinate(),name.getyCoordinate(),name.getName(), name.getid(), name.gettype(), name.getHeight(), name.getWidth()));
			return val;
		}
		else {
			return val;
		}}
	
	private boolean checkPmid(Productionmachine pm){
	    for (Productionmachine ch : pmlist) {
	        if (pm.getName().equals(ch.getName())) {
	            return false;  
	        }
	    }
	    return true;  } 
	
	public boolean addProdmach(Productionmachine pm){
		boolean val=checkPmid(pm);
		if(val==true){
			this.pmlist.add(new Productionmachine(pm.getxCoordinate(),pm.getyCoordinate(),pm.getName(), pm.getcapacity(), pm.getstatus(), pm.getHeight(),pm.getWidth() ));
			return val;
		}
		else {
			return val;
		}}
	private boolean checkPAid(ProductionArea pa){
	    for (ProductionArea ch : palist) {
	        if (pa.getName().equals(ch.getName())) {
	            return false;  
	        }
	    }
	    return true;  }
	
	public boolean addProdArea(ProductionArea pa){
		boolean val=checkPAid(pa);
		if(val==true){
			this.palist.add(new ProductionArea(pa.getxCoordinate(),pa.getyCoordinate(),pa.getName(), pa.getcapacity(), pa.getstatus(), pa.getHeight(),pa.getWidth() ));
			return val;
		}
		else {
			return val;
		}}
	private boolean checkCsid(Chargingstation cs){
	    for (Chargingstation ch: cslist) {
	        if (cs.getName().equals(cs.getName())) {
	            return false;  
	        }
	    }
	    return true;  }
	
	public boolean addChargStat(Chargingstation cs){
		boolean val=checkCsid(cs);
		if(val==true){
			this.cslist.add(new Chargingstation(cs.getxCoordinate(),cs.getyCoordinate(),cs.getName(), cs.getcapacity(), cs.getstatus(), cs.getHeight(),cs.getWidth() ));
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
	    for (Room room : rooms) {
	        l.add(room.getid()); 
	    }
	    return l;
	}
	public ArrayList<String> getchargingstationlist() {
	    final ArrayList<String> l = new ArrayList<>();  // Initialize the ArrayList
	    for (Chargingstation cs : cslist) {
	        l.add(cs.getName());  // Assuming the Robot class has a getName() method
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
        components.addAll(palist);
        components.addAll(cslist);
        components.addAll(list_comp);
        return components;
    }

	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setId(String id) {
	}
	@Override
	public void behave() {
		for (Component component : list_comp) {
			component.behave();
		}
	}
	
	public void simulate() {
	    for (Robot rob : robotlist) {
	        rob.behave();
	    }
	    for (Productionmachine pm : pmlist) {
	        pm.behave();
	    }
	}
	public void runSimulationLoop() {
	    new Thread(() -> {
	        while (isSimulationStarted) {
	            simulate();         // Update robots/machines
	            notifyObservers();  // Trigger canvas repaint
	            try {
	                Thread.sleep(100); // Adjust speed of updates
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	    }).start();
	}
	// Method to start the simulation
	 public void startSimulation() {
		 isSimulationStarted = true;
		 runSimulationLoop();
	 }

    // Method to stop the simulation
    public void stopSimulation() {
        isSimulationStarted = false;
        notifyObservers();
    }

    // Method to check if the simulation is running
    public boolean isSimulationStarted() {
        return isSimulationStarted;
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
		return false;
	}
	public void notifyObservers() {
        for (Observer observer : list_obs) {
            observer.modelChanged();
            }
	}
	public boolean addComponent(Component component) {
	    if (component instanceof Robot) {
	        ((Robot) component).setComponentList(this.list_comp);
	    }

	    // Add to the internal list
	    if (list_comp == null) {
	        list_comp = new ArrayList<>();
	    }

	    boolean added = list_comp.add(component);

	    if (added) {
	        notifyObservers();
	    }

	    return added;
	}

	
}

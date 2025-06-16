package robotsim;
import java.util.Set;
import java.util.HashSet;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Collection;
import fr.tp.inf112.projects.canvas.controller.*;
 import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.view.*;


public class Factory extends Component implements Canvas, Observable{
	private ArrayList<Room> rooms;
	private ArrayList<Robot> robotlist;
	private ArrayList<Productionmachine> pmlist;
	private ArrayList<ProductionArea> palist;
	private ArrayList<Chargingstation> cslist;
	private ArrayList<Conveyor> cvlist;
	private Set<Observer> list_obs;
	private ArrayList<Component> list_comp = new ArrayList<>();
    private boolean isSimulationStarted;
	
	public Factory(int x, int y, String name, int w, int h, ArrayList<Robot> r, ArrayList<Room> rooms,ArrayList<Productionmachine> pmlist,ArrayList<ProductionArea> palist,ArrayList<Chargingstation> cslist,ArrayList<Conveyor> cvlist, Set<Observer> Obs) {
		super(x, y, name,w,h);
		this.robotlist = r;
		this.rooms = rooms;
		this.pmlist = pmlist;
		this.palist = palist;
		this.cslist = cslist;
		this.cvlist = cvlist;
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
	
	public boolean addRobot(Robot robot_to_add) {
	    if (checkRobotName(robot_to_add)) {
	        if (!robotlist.contains(robot_to_add)) {
	            this.robotlist.add(robot_to_add);
	            this.addComponent(robot_to_add);
	            return true;
	        } else {
	            System.out.println("Robot déjà présent dans la liste.");
	            return false;
	        }
	    } else {
	        System.out.println("Nom du robot déjà utilisé.");
	        return false;
	    }
	}
	
	private boolean checkRoomid(Room chambre){
	    for (Room ch : rooms) {
	        if (chambre.getid().equals(ch.getid())) {
	            return false;   
	        }
	    }
	    return true;    
	}

	public boolean addRoom(Room name){
		    if (checkRoomid(name)) {
		        if (!pmlist.contains(name)) {
		            this.rooms.add(name);
		            this.addComponent(name);
		            return true;
		        } else {
		            System.out.println("room already present");
		            return false;
		        }
		    } else {
		        System.out.println("room id already used.");
		        return false;
		    }
		}
	
	private boolean checkProdmach(Productionmachine pmtest){
	    for (Productionmachine pm : pmlist) {
	        if (pmtest.getName().equals(pm.getName())) {
	            return false;  
	        }
	    }
	    return true;  
	}
	
	public boolean addProdmach(Productionmachine pm) {
	    if (checkProdmach(pm)) {
	        if (!pmlist.contains(pm)) {
	            this.pmlist.add(pm);
	            this.addComponent(pm);
	            return true;
	        } else {
	            System.out.println("Machine already present in list");
	            return false;
	        }
	    } else {
	        System.out.println("machine id already used");
	        return false;
	    }
	}
	private boolean checkPAid(ProductionArea pa){
	    for (ProductionArea ch : palist) {
	        if (pa.getName().equals(ch.getName())) {
	            return false;  
	        }
	    }
	    return true;  
	}
	
	public boolean addProdArea(ProductionArea pa) {
	    if (checkPAid(pa)) {
	        if (!palist.contains(pa)) {
	            this.palist.add(pa);
	            this.addComponent(pa); // Assure l'affichage dans la simulation
	            return true;
	        } else {
	            System.out.println("Production area déjà présente.");
	            return false;
	        }
	    } else {
	        System.out.println("ID de la zone de production déjà utilisé.");
	        return false;
	    }
	}
	private boolean checkCsid(Chargingstation cs){
	    for (Chargingstation ch: cslist) {
	        if (cs.getName().equals(cs.getName())) {
	            return false;  
	        }
	    }
	    return true;  
	}
	
	public boolean addChargStat(Chargingstation cs) {
	    if (checkCsid(cs)) {
	        if (!cslist.contains(cs)) {
	            this.cslist.add(cs);
	            this.addComponent(cs); // pour que ce soit visible
	            return true;
	        } else {
	            System.out.println("Charging station déjà présente.");
	            return false;
	        }
	    } else {
	        System.out.println("ID de la station déjà utilisé.");
	        return false;
	    }
	}
	private boolean checkCvid(Conveyor cv){
	    for (Conveyor ch : cvlist) {
	        if (cv.getName().equals(cv.getName())) {
	            return false;  
	        }
	    }
	    return true;  
	}
	
	public boolean addConveyor(Conveyor cv) {
	    if (checkCvid(cv)) {
	        if (!cvlist.contains(cv)) {
	            this.cvlist.add(cv);
	            this.addComponent(cv); // important pour l'affichage
	            return true;
	        } else {
	            System.out.println("Conveyor déjà présent.");
	            return false;
	        }
	    } else {
	        System.out.println("ID du Conveyor déjà utilisé.");
	        return false;
	    }
	}
	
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
	}
	
	@Override
	public String toString() {
		return "Je suis l'usine " + getName() + ". Je contiens les robots "+ getrobotlist()+" et les pièces "+getroomlist();
	}
	

	
    public Collection<Figure> getFigures() {
        Collection<Figure> components = new ArrayList<>();
        components.addAll(rooms); 
        components.addAll(robotlist);
        components.addAll(pmlist);
        components.addAll(palist);
        components.addAll(cslist);
        components.addAll(cvlist);
        components.addAll(list_comp);
        return components;
    }

	@Override
	public String getId() {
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
	public ArrayList<Component> getComponents() {
		return list_comp;
	}

	public void setComponents(ArrayList<Component> components) {
		this.list_comp = components;
	}
	public boolean addComponent(Component component) {
	    if (list_comp == null) {
	        list_comp = new ArrayList<>();
	    }

	    if (list_comp.contains(component)) {
	        return false; 
	    }

	    if (component instanceof Robot) {
	        ((Robot) component).setComponentList(this.list_comp);
	    }

	    boolean added = list_comp.add(component);

	    if (added) {
	        notifyObservers();
	    }

	    return added;
	}
	
	public void removeComponent(Component component) {
		list_comp.remove(component);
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
	public void runSimulationLoop() {
	    new Thread(() -> {
	        while (isSimulationStarted) {
	            simulate();         // Update robots/machines
	            notifyObservers();  // Trigger canvas repaint
	            try {
	                Thread.sleep(50); // Adjust speed of updates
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
    public void cleanup() {
	    if (isSimulationStarted) {
	        stopSimulation();
	    }
	    for (Component comp :list_comp) {
	    	comp = null;
	    }
	    list_comp.clear();
	}
		public boolean isObstacle(Position pos) {
		for (Component c : list_comp) {
            if (c.overlaps(pos)) return true;
        }
		return false;
	}

	

	
}

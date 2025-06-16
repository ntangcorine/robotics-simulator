package robotsim;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import fr.tp.inf112.projects.canvas.model.*;
import shape.MyOvalShape;

public class Robot extends Component implements OvalShape, Figure {
	  private String name;
	  private int speed;
	  private Room chambre; 
	  private Style style;  
	  private ArrayList<Component> list_comp;
	  private FactoryPathFinder pathFinder;
	  private List<Position> path;
	  private int currentPathIndex = 0;
	  private Position currentPosition;
	  private Component currentTarget;
	  private Queue<Component> targetQueue= new LinkedList<>();
	  
	  public Robot(int x, int y,String name,int w, int h, int speed, Room chambre, Style style) {
	    super(x,y,name, w, h);
	    this.speed = speed;
	    this.chambre=chambre;
	    this.style = style;
	     
	  }
	  public int getSpeed(){
	    return speed;
	  }
	  public Room getChambre(){
	    
	    return chambre;
	  }
	  public Integer getChambreid(){
	    
	    return chambre.getid();
	  }
	  
	    public void move(Component nextStep) {
	      
	    	targetQueue.add(nextStep);
	      /*int currentx=getxCoordinate();
	      int currenty=getyCoordinate();
	        // Calculate the difference in coordinates between the robot and the target
	        int deltaX = nextStep.getxCoordinate() - this.getxCoordinate();
	        int deltaY = nextStep.getyCoordinate() - this.getyCoordinate();

	        int directionX = Integer.compare(deltaX, 0);
	        int directionY = Integer.compare(deltaY, 0);
	        

	        setxCoordinate(currentx + directionX * speed);
	        setyCoordinate(currenty + directionY * speed);
	        System.out.println(getName() + " moved to: (" + getxCoordinate() + ", " + getyCoordinate() + ")");*/

	    }
	  
	  public  ArrayList<Component> getArrayList(){
	    return list_comp;}
	  public void setComponentList(ArrayList<Component> list) {
	      this.list_comp = list;
	  }
	  
	  @Override
	  public String toString() {
	    return "Je m'appelle " + getName() + " et j'avance à " + getSpeed() + " km/h"+ ". Je me trouve dans la chambre "+getChambreid();
	  }
	  
	  
	  @Override
	  public Shape getShape() {
	      return new MyOvalShape(getWidth(), getHeight());
	  }
	  @Override
	    public Style getStyle() {
	        return style;
	    }
	  
	  public void setPathFinder(FactoryPathFinder pathFinder) {
		    this.pathFinder = pathFinder;
		}
	  
	  public void behave() {
		    if ((path == null || currentPathIndex >= path.size()) && !targetQueue.isEmpty()) {
		        currentTarget = targetQueue.poll(); // prochaine cible
		        path = pathFinder.findPath(getCurrentComponent(), currentTarget);
		        currentPathIndex = 0;

		        if (path == null || path.isEmpty()) {
		            System.out.println("Aucun chemin trouvé vers " + currentTarget.getName());
		            return;
		        }
		    }

		    if (path != null && currentPathIndex < path.size()) {
		        Position nextPos = path.get(currentPathIndex++);
		        setxCoordinate(nextPos.getX());
		        setyCoordinate(nextPos.getY());
		        System.out.println(getName() + " → " + nextPos);
		    }
		}

		
	  /*
	  @Override
	  public void behave() {
	        if (currentPath != null && !currentPath.isEmpty()) {
	            Position nextStep = currentPath.remove(0);
	            move(nextStep);  // Update robot's coordinates
	        }
	    }
	@Override
	public Color getBackgroundColor() {
		
		return null;
	}*/
	
	  private Component getCurrentComponent() {
		    if (list_comp == null) return null;

		    Position myPos = new Position(getxCoordinate(), getyCoordinate());

		    for (Component c : list_comp) {
		        if (c.overlaps(myPos)) {
		            return c;
		        }
		    }
		    return null; // ou new Component(...) si nécessaire
		}

	  
	  
	}
	

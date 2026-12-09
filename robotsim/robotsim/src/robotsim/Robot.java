package robotsim;

import fr.tp.inf112.projects.canvas.model.OvalShape;

import java.awt.Graphics;
import java.util.ArrayList;

import fr.tp.inf112.projects.canvas.model.*;

public class Robot extends Component implements OvalShape, Figure {
	private String name;
	private int speed;
	private Room chambre; 
	private final int width;
	private final int height;
	private Style style;	
	private ArrayList<Component> list_comp;
	
	public Robot(int x, int y,String name, int speed, Room chambre, int width, int height, Style style) {
		super(x,y,name);
		this.speed = speed;
		this.chambre=chambre;
		this.width = width;
		this.height = height;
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
	
    public void move(Component target) {
    	
    	int currentx=getxCoordinate();
    	int currenty=getyCoordinate();
        // Calculate the difference in coordinates between the robot and the target
        int deltaX = target.getxCoordinate() - this.getxCoordinate();
        int deltaY = target.getyCoordinate() - this.getyCoordinate();

        int directionX = Integer.compare(deltaX, 0);
        int directionY = Integer.compare(deltaY, 0);
        

        setxCoordinate(currentx + directionX * speed);
        setyCoordinate(currenty + directionY * speed);
        System.out.println(getName() + " moved to: (" + getxCoordinate() + ", " + getyCoordinate() + ")");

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
	public int getWidth() {
		return width;
	}
	
	@Override
	public int getHeight() {
		return height;
	}
	
	@Override
	public Shape getShape() {
	    return new MyOvalShape(getWidth(), getHeight());
	}
	@Override
    public Style getStyle() {
        return style;
    }

	@Override
	public void behave() {
	    if (list_comp == null || list_comp.size() < 2) return;

	    // Find the robot’s position in the list
	    int index = list_comp.indexOf(this);
	    if (index >= 0 && index + 1 < list_comp.size()) {
	        Component target = list_comp.get(index + 1);
	        System.out.println(getName() + " is moving toward " + target.getName());
	        move(target);  // This updates coordinates
	    }
	}/*
	@Override
	public void behave() {
	    if (chambre == null) return; // target is null = don't move

	    int targetX = chambre.getxCoordinate();
	    int targetY = chambre.getyCoordinate();

	    // Stop moving if already there
	    if (getxCoordinate() == targetX && getyCoordinate() == targetY) {
	        System.out.println(getName() + " has arrived at " + chambre.getName());
	        return;
	    }

	    move(chambre);  // Move toward assigned room
	    System.out.println(getName() + " moved to: (" + getxCoordinate() + ", " + getyCoordinate() + ")");
	}*/

	
	
}
	

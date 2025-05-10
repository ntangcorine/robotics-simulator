package robotsim;

import fr.tp.inf112.projects.canvas.model.OvalShape;

import java.util.ArrayList;

import fr.tp.inf112.projects.canvas.model.*;

public class Robot extends component implements OvalShape, Figure {
	private String name;
	private int speed;
	private room chambre; 
	private final int width;
	private final int height;
	private ArrayList<component> list_comp;
	
	public Robot(int x, int y,String name, int speed, room chambre, int width, int height) {
		super(x,y,name);
		this.speed = speed;
		this.chambre=chambre;
		this.width = width;
		this.height = height;
		 
	}
	public int getSpeed(){
		return speed;
	}
	public room getChambre(){
		
		return chambre;
	}
	public Integer getChambreid(){
		
		return chambre.getid();
	}
	
    public void move(component target) {
    	
    	int currentx=getxCoordinate();
    	int currenty=getyCoordinate();
        // Calculate the difference in coordinates between the robot and the target
        int deltaX = target.getxCoordinate() - this.getxCoordinate();
        int deltaY = target.getyCoordinate() - this.getyCoordinate();

        int directionX = Integer.compare(deltaX, 0);
        int directionY = Integer.compare(deltaY, 0);

        setxCoordinate(currentx + directionX * speed);
        setyCoordinate(currenty + directionY * speed);
    }
	
	public  ArrayList<component> getArrayList(){
	return list_comp;}
	
	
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
	    return new myOvalShape(getWidth(), getHeight());
	}
	
	
	@Override
	public void behave() {
		component c;
		ArrayList<component> listcomp = getArrayList();
		for (int i=0; i<listcomp.size();i++) {
			c= listcomp.get(i);
			if (c.getxCoordinate()==(getxCoordinate()) && c.getyCoordinate()==(getyCoordinate())) {
				i+=1;
				c=listcomp.get(i);
			    move(c);
			    
			};
		}
		
	}
	
	
}
	

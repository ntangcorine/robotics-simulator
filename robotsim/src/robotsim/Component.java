package robotsim;
import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.*;

public abstract class component implements Figure ,Shape, Style, Color{
	private int xcoord;
	private int ycoord;
	private String name;
	public final Color bordercolor= new RGBColor (120,100,80);
	public final Color bgcolor= new RGBColor (100,0,80);

	
	public component(int x, int y, String name) {
		this.xcoord=x;
		this.ycoord=y;
		this.name=name;

	}
	
	 public void setxCoordinate(int x) {
	        this.xcoord = x;
	    }
	 public void setyCoordinate(int y) {
	        this.ycoord = y;
	    }
	 
	 
	@Override
	public String getName(){return name;};
	
	@Override
	public int getxCoordinate(){return xcoord;};
	
	@Override
	public int getyCoordinate(){return ycoord;};
	
	@Override
	public Style getStyle(){return null ;};
	
	@Override
	public Shape getShape(){return null ;};
	
	public double getxcoord() {return xcoord;}
	public double getycoord() {return ycoord;}

	@Override
	public Color getBackgroundColor() {
		return null;
	}

	@Override
	public Stroke getStroke() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getRedComponent() {
		// TODO Auto-generated method stub
		return 100;
	}

	@Override
	public int getGreenComponent() {
		// TODO Auto-generated method stub
		return 20;
	}

	@Override
	public int getBlueComponent() {
		// TODO Auto-generated method stub
		return 120;
	}
	public void behave(){
	}

}

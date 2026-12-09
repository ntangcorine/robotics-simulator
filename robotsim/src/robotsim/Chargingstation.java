package robotsim;

import fr.tp.inf112.projects.canvas.model.Shape;
import fr.tp.inf112.projects.canvas.model.OvalShape;

public class Chargingstation extends component implements OvalShape {
	boolean state;
	public Chargingstation( int x, int y, String name,boolean state) {
		super (x,y,name);
		this.state=state;		// TODO Auto-generated constructor stub
	}
	

	@Override
	public int getWidth() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getHeight() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	@Override
	public Shape getShape() {
	    return new myOvalShape(getWidth(), getHeight());
	}
	@Override
	public void behave() {
	}

}

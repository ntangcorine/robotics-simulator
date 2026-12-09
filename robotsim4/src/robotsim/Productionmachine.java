package robotsim;

import fr.tp.inf112.projects.canvas.model.*;
import shape.MyRectangleShape;

public class Productionmachine extends Component implements RectangleShape, Figure {
	private Integer capacity;
	private boolean status;
	private String name;
	
	public Productionmachine(int x, int y,String name,int w,int h,  Integer cap, boolean stat ) {
		super(x,y,name,w,h);
		this.capacity=cap;
		this.status=stat;
	}
	
	public Integer getCapacity(){return capacity;}
	public boolean getStatus(){return status;}
	
	@Override
	public Shape getShape() {
	    return new MyRectangleShape(getWidth(), getHeight());
	}
	@Override
	public void behave() {
	}
}


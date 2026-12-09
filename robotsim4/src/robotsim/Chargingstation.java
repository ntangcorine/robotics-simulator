package robotsim;

import fr.tp.inf112.projects.canvas.model.Shape;
import shape.MyRectangleShape;
import fr.tp.inf112.projects.canvas.model.OvalShape;
import fr.tp.inf112.projects.canvas.model.RectangleShape;

public class Chargingstation extends Component implements RectangleShape {
	boolean state;
	private Integer capacity;
	private String name;
	public Chargingstation( int x, int y, String name,int w,int h,Integer cap,boolean state) {
		super (x,y,name,w,h);
		this.name = name;
		this.capacity = cap;
		this.state=state;
	}
	public Integer getCapacity(){return capacity;}
	public boolean getStatus(){return state;}
	
	@Override
	public Shape getShape() {
	    return new MyRectangleShape(getWidth(), getHeight());
	}
	@Override
	public void behave() {
	}

}

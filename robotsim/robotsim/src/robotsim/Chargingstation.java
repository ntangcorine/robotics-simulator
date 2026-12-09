package robotsim;

import fr.tp.inf112.projects.canvas.model.Shape;
import fr.tp.inf112.projects.canvas.model.OvalShape;
import fr.tp.inf112.projects.canvas.model.RectangleShape;

public class Chargingstation extends Component implements RectangleShape {
	boolean state;
	private Integer capacity;
	private String name;
	private int height;
	private int width;
	public Chargingstation( int x, int y, String name,Integer cap,boolean state, int w, int h) {
		super (x,y,name);
		this.name = name;
		this.capacity = cap;
		this.state=state;
		this.width = w;
		this.height = h;
	}
	public Integer getcapacity(){return capacity;}
	public boolean getstatus(){return state;}
	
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
	    return new MyRectangleShape(getWidth(), getHeight());
	}
	@Override
	public void behave() {
	}

}

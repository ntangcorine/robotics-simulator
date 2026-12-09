package robotsim;

import fr.tp.inf112.projects.canvas.model.*;

public class Productionmachine extends Component implements RectangleShape, Figure {
	private Integer capacity;
	private boolean status;
	private String name;
	private int height;
	private int width;
	
	public Productionmachine(int x, int y,String name, Integer cap, boolean stat, int h,int w ) {
		// TODO Auto-generated constructor stub
		super(x,y,name);
		this.capacity=cap;
		this.status=stat;
		this.name=name;
		this.height=h;
		this.width=w;
	}
	
	public Integer getcapacity(){return capacity;}
	public boolean getstatus(){return status;}

	@Override
	public int getWidth() {
		// TODO Auto-generated method stub
		return width;
	}

	@Override
	public int getHeight() {
		// TODO Auto-generated method stub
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

package robotsim;

import fr.tp.inf112.projects.canvas.model.*;
public class ProductionArea extends Component implements RectangleShape, Figure{
	private String paname;
	private int width, height;
	private Integer capacity;
	private boolean status;
	public ProductionArea(int x, int y, String name, Integer cap, boolean stat, int h,int w) {
		super(x, y, name);
		this.paname = name;
		this.capacity = cap;
		this.status = stat;
		this.width =w;
		this.height = h;
		
	}
	public Integer getcapacity(){return capacity;}
	public boolean getstatus(){return status;}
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

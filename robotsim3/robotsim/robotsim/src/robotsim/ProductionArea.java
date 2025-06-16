package robotsim;

import fr.tp.inf112.projects.canvas.model.*;
import shape.MyRectangleShape;
public class ProductionArea extends Component implements RectangleShape, Figure{
	private Integer capacity;
	private boolean status;
	public ProductionArea(int x, int y, int w,int h,String name, Integer cap, boolean stat) {
		super(x, y, name,w,h);
		this.capacity = cap;
		this.status = stat;
		
	}
	public Integer getcapacity(){return capacity;}
	public boolean getstatus(){return status;}

	@Override
	public Shape getShape() {
	    return new MyRectangleShape(getWidth(), getHeight());
	}
	@Override
	public void behave() {
	}
	
	

}

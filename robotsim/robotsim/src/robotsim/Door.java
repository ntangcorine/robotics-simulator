package robotsim;

import java.util.ArrayList;
import fr.tp.inf112.projects.canvas.model.*;

public class Door extends Component implements RectangleShape,Figure{
	private Integer id;
	private Integer width;
	private Integer height;
	private ArrayList<Room> conroom;
	

	public Door(int x, int y,String name, Integer id,ArrayList<Room> conroom,int width, int height) {
		super(x,y,name);
		this.conroom=conroom;
		this.id=id;
		this.width=width;
		this.height=height;
	}
	
	public Integer getid(){return id;	}	
	
	public ArrayList<Room> getconroom(){return conroom;	}	
	@Override
	public int getWidth() {
		return width;
	}
	
	@Override
	public int getHeight() {
		return height;
	}
	

	@Override
	public String toString() {
		return "Je suis la porte " + getid() + " et je relie les chambre " + getconroom() ;
	}	
	
	@Override
	public Shape getShape() {
	    return new MyRectangleShape(getWidth(), getHeight());
	}
	
}

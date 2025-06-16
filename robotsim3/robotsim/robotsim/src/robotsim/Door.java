package robotsim;

import java.util.ArrayList;
import fr.tp.inf112.projects.canvas.model.*;
import shape.MyRectangleShape;

public class Door extends Component implements RectangleShape,Figure{
	private Integer id;
	private ArrayList<Room> conroom;
	

	public Door(int x, int y,String name,int w, int h, Integer id,ArrayList<Room> conroom,int width, int height) {
		super(x,y,name,w,h);
		this.conroom=conroom;
		this.id=id;
	}
	
	public Integer getid(){return id;	}	
	
	public ArrayList<Room> getconroom(){return conroom;	}	

	

	@Override
	public String toString() {
		return "Je suis la porte " + getid() + " et je relie les chambre " + getconroom() ;
	}	
	
	@Override
	public Shape getShape() {
	    return new MyRectangleShape(getWidth(), getHeight());
	}
	
}

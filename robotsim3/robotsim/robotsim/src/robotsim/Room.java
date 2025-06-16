package robotsim;
 //import fr.tp.inf112.projects.canvas.model.impl.*;
import fr.tp.inf112.projects.canvas.model.*;
import shape.MyRectangleShape;


public class Room extends Component implements RectangleShape, Figure {
	private Integer id;
	private String type;


	public Room(int x, int y,String name,int w, int h,Integer id, String type) {
		super(x,y,name,w,h);
		this.id=id;
		this.type=type;

		// TODO Auto-generated constructor stub
	}
	public Integer getid() {return id;}
	public String gettype() {return type;}
	
	@Override
	public String toString() {
		return "Je suis la chambre " + getid() + " et je suis une chambre de type " + gettype();
	}	

	
	@Override
	public Shape getShape() {
	    return new MyRectangleShape(getWidth(), getHeight());
	}
}

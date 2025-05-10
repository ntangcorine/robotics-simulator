package robotsim;
 //import fr.tp.inf112.projects.canvas.model.impl.*;
import fr.tp.inf112.projects.canvas.model.*;


public class room extends component implements RectangleShape, Figure {
	private Integer id;
	private String type;
	private Integer height;
	private Integer width;


	public room(int x, int y,String name,Integer id, String type, int h, int w) {
		super(x,y,name);
		this.id=id;
		this.type=type;
		this.height=h;
		this.width=w;
		// TODO Auto-generated constructor stub
	}
	public Integer getid() {return id;}
	public String gettype() {return type;}
	
	@Override
	public String toString() {
		return "Je suis la chambre " + getid() + " et je suis une chambre de type " + gettype();
	}	
	@Override
	public int getHeight() {return height;};
	
	@Override
	public int getWidth() {return width;};
	
	@Override
	public Shape getShape() {
	    return new myRectangleShape(getWidth(), getHeight());
	}
}

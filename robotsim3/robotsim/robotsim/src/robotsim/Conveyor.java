package robotsim;

import java.util.HashSet;
import java.util.Set;

import fr.tp.inf112.projects.canvas.model.Point;
import fr.tp.inf112.projects.canvas.model.PolygonShape;
import fr.tp.inf112.projects.canvas.model.RectangleShape;
import fr.tp.inf112.projects.canvas.model.Shape;
import shape.MyPoint;
import shape.MyPolygonShape;

public class Conveyor extends Component implements PolygonShape {

		private Integer capacity;
		private boolean status;
		
		public Conveyor(int x, int y,String name, int w,int h,Integer cap, boolean stat ) {
			super(x,y,name,w,h);
			this.capacity=cap;
			this.status=stat;
	
		}
		
		public Integer getCapacity(){return capacity;}
		public boolean getStatus(){return status;}
		
		
		@Override
		public Set<Point> getPoints() {
			Set<Point> points = new HashSet<>();
			int x = this.getxCoordinate(); // Assuming Component has getX()
			int y = this.getyCoordinate(); // Assuming Component has getY()

			points.add(new MyPoint(x, y));                         // Top-left
			points.add(new MyPoint(x + this.getWidth(), y));                 // Top-right
			points.add(new MyPoint(x + this.getWidth(), y + this.getHeight()));        // Bottom-right
			points.add(new MyPoint(x, y + this.getHeight()));                // Bottom-left

			return points;
		}
		 @Override
		    public Shape getShape() {
		        return new MyPolygonShape(getPoints());
		    }

		@Override
		public void behave() {
		}


}

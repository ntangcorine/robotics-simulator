package robotsim;
import fr.tp.inf112.projects.canvas.model.*;

public class myOvalShape implements OvalShape {

		private int width, height;

	    public myOvalShape(int width, int height) {
	        this.width = width;
	        this.height = height;
	    }

	    @Override
	    public int getWidth() {
	        return width;}

	    @Override
	    public int getHeight() {
	        return height;
	    }

	}



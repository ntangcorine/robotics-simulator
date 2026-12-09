package robotsim;

import fr.tp.inf112.projects.canvas.model.RectangleShape;

public class myRectangleShape implements RectangleShape {

		private int width, height;

	    public myRectangleShape(int width, int height) {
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

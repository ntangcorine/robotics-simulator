package robotsim;
import java.awt.Graphics2D;

import fr.tp.inf112.projects.canvas.model.*;
import java.awt.Color;

public class MyOvalShape implements OvalShape {

		private int width, height;

	    public MyOvalShape(int width, int height) {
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



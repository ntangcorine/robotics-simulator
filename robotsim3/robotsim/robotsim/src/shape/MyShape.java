package shape;

import fr.tp.inf112.projects.canvas.model.Shape;

public class MyShape implements Shape{

	private int width, height;

    public MyShape(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}

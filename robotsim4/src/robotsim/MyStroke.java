package robotsim;

import fr.tp.inf112.projects.canvas.model.Color;
import fr.tp.inf112.projects.canvas.model.Stroke;

public class MyStroke implements Stroke{
	private int thickness;
    private boolean dashed = false;
    private Color color;

	public MyStroke(int thickness, Color color) {
		this.thickness = thickness;
        this.color = color;
	}

	@Override
	public Color getColor() {
		return color;
	}

	@Override
	public float getThickness() {
		return thickness;
	}

	@Override
	public float[] getDashPattern() {
		return new float[] {10, 5};
	}

}

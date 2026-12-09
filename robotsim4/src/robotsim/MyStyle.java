package robotsim;

import fr.tp.inf112.projects.canvas.model.Color;
import fr.tp.inf112.projects.canvas.model.Stroke;
import fr.tp.inf112.projects.canvas.model.Style;

public class MyStyle implements Style{
	private Color fillColor;
    private Stroke stroke;

	public MyStyle(Color fillColor, Stroke stroke) {
		this.fillColor = fillColor;
		this.stroke = stroke;
	}
	public void setFillColor(Color fillColor) {
        this.fillColor = fillColor;
    }

    public void setStroke(Stroke stroke) {
        this.stroke = stroke;
    }

	@Override
	public Color getBackgroundColor() {
		return fillColor;
	}

	@Override
	public Stroke getStroke() {
		return stroke;
	}

}

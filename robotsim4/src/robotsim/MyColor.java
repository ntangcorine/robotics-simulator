package robotsim;

import fr.tp.inf112.projects.canvas.model.Color;

public class MyColor implements Color {
	private int r, g, b;

	public MyColor(int r, int g, int b) {
		this.r = r;
        this.g = g;
        this.b = b;
	}

	@Override
	public int getRedComponent() {
		return r;
	}

	@Override
	public int getGreenComponent() {
		return g;
	}

	@Override
	public int getBlueComponent() {
		return b;
	}

}

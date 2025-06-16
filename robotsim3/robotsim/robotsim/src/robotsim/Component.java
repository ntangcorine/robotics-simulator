package robotsim;

import java.io.Serializable;

import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.*;

@SuppressWarnings("serial")
public abstract class Component implements Figure, Shape, Style, Color, Serializable {

    private int xcoord;
    private int ycoord;
    private String name;
    private int width;
    private int height;

    public final Color bordercolor = new RGBColor(120, 100, 80);
    public final Color bgcolor = new RGBColor(100, 0, 80);

    public Component(int x, int y, String name, int width, int height) {
        this.xcoord = x;
        this.ycoord = y;
        this.name = name;
        this.width = width;
        this.height = height;
    }

    public void setxCoordinate(int x) {
        this.xcoord = x;
    }

    public void setyCoordinate(int y) {
        this.ycoord = y;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getxCoordinate() {
        return xcoord;
    }

    @Override
    public int getyCoordinate() {
        return ycoord;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public Style getStyle() {
        return null;
    }

    @Override
    public Shape getShape() {
        return null;
    }

    @Override
    public Color getBackgroundColor() {
        return null;
    }

    @Override
    public Stroke getStroke() {
        return null;
    }

    @Override
    public int getRedComponent() {
        return 100;
    }

    @Override
    public int getGreenComponent() {
        return 20;
    }

    @Override
    public int getBlueComponent() {
        return 120;
    }

    public void behave() {
        // Par défaut : ne fait rien
    }

    public Position getPosition() {
        return new Position(xcoord, ycoord);
    }

    public boolean overlaps(Position pos) {
        if (pos == null) return false;

        return pos.getX() >= xcoord &&
               pos.getX() < xcoord + width &&
               pos.getY() >= ycoord &&
               pos.getY() < ycoord + height;
    }
}
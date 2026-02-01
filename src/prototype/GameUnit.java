package prototype;

import java.awt.*;
import java.awt.geom.Point2D;

public abstract class GameUnit implements Cloneable {
    private Point2D position;
    public GameUnit(){
        this.position = new Point2D.Float(0,0);
    }
    public GameUnit(float x, float y) {
        this.position = new Point2D.Float(x,y);
    }
    public void move(float x, float y) {
        this.position = new Point2D.Float(x,y);
    }
    public Point2D getPosition() {
        return position;
    }
    public GameUnit clone() throws CloneNotSupportedException {
        GameUnit clone=(GameUnit)  super.clone();
        clone.intialize();
        return clone;
    }
    protected void intialize(){
        this.position = new Point2D.Float(0,0);
        reset();
    }
    protected abstract void reset();

}
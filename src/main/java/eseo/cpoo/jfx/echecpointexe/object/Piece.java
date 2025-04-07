package eseo.cpoo.jfx.echecpointexe.object;

import eseo.cpoo.jfx.echecpointexe.object.Pieces.actions.Movable;
import javafx.scene.paint.Color;

import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.List;

public abstract class Piece {
    private String type;
    private Color color;
    private Point2D.Float position;
    private String renderUrl;
    private final Movable movable;

    public Piece(String type) {
        this.type = type;
        this.movable = new Movable(type);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Point2D.Float getPosition() {
        return position;
    }

    public void setPosition(Point2D.Float position) {
        this.position = position;
    }

    public String getRenderUrl() {
        return renderUrl;
    }

    public void setRenderUrl() {
        String colorName = (this.color.equals(Color.BLACK)) ? "black" : "white";
        this.renderUrl = "/eseo/cpoo/jfx/echecpointexe/images/Chess_" + this.getType() + "_" + colorName + ".png";
    }

    public int getX() {
        return (int) position.x;
    }

    public int getY() {
        return (int) position.y;
    }

    public void findValidDestinations(Piece[][] board) {
        movable.calculateDestinations(this, getX(), getY(), board);
    }

    public List<Point> getValidDestinations() {
        return movable.getValidDestinations();
    }
}

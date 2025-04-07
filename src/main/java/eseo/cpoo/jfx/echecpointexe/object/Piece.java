package eseo.cpoo.jfx.echecpointexe.object;

import eseo.cpoo.jfx.echecpointexe.object.Pieces.actions.Movable;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.util.List;

public abstract class Piece {
    private String type;
    private Color color;
    private Point2D position;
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

    public Point2D getPosition() {
        return position;
    }

    public void setPosition(Point2D position) {
        this.position = position;
    }

    public String getRenderUrl() {
        return renderUrl;
    }

    public void setRenderUrl() {
        String colorName = (Color.BLACK.equals(this.color)) ? "black" : "white";
        this.renderUrl = "/eseo/cpoo/jfx/echecpointexe/images/Chess_" + this.getType() + "_" + colorName + ".png";
    }

    public int getX() {
        return (int) position.getX();
    }

    public int getY() {
        return (int) position.getY();
    }

    public void findValidDestinations(Piece[][] board) {
        movable.calculateDestinations(this, getX(), getY(), board);
    }

    public List<javafx.geometry.Point2D> getValidDestinations() {
        return movable.getValidDestinations();
    }
}

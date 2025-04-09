package eseo.cpoo.jfx.echecpointexe.object;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public abstract class Piece {
    protected String type;
    protected Color color;
    protected Point2D position;
    protected String renderUrl;
    protected final List<Point2D> validDestinations = new ArrayList<>();
    public abstract void calculateDestinations(Piece[][] board);


    public Piece(String type) {
        this.type = type;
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
        validDestinations.clear();
        calculateDestinations(board);
    }

    public List<Point2D> getValidDestinations() {
        return validDestinations;
    }

    protected void addDestination(int x, int y) {
        if (x >= 0 && x < 8 && y >= 0 && y < 8) {
            validDestinations.add(new Point2D(x, y));
        }
    }

    protected void addLineMoves(Piece[][] board, int dx, int dy) {
        int x = getX() + dx;
        int y = getY() + dy;

        while (inBounds(x, y)) {
            if (board[y][x] == null) {
                addDestination(x, y);
            } else {
                if (!board[y][x].getColor().equals(this.color)) {
                    addDestination(x, y); // capture
                }
                break; // bloqué par une pièce
            }
            x += dx;
            y += dy;
        }
    }

    protected boolean isFree(int x, int y, Piece[][] board) {
        return inBounds(x, y) && board[y][x] == null;
    }

    protected boolean canCapture(int x, int y, Piece[][] board) {
        return inBounds(x, y) &&
                board[y][x] != null &&
                !board[y][x].getColor().equals(this.color);
    }

    protected boolean inBounds(int x, int y) {
        return x >= 0 && x < 8 && y >= 0 && y < 8;
    }

    protected  void calculateDestinations(){}


}


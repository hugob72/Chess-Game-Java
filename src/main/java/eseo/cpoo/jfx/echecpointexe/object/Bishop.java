package eseo.cpoo.jfx.echecpointexe.object;

import eseo.cpoo.jfx.code.Pieces.Piece;

import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Bishop extends Piece {

    private ArrayList<Point2D.Float> allNextPositions;

    public Bishop() {
        super(true, "eseo/cpoo/jfx/demo/images/Chess_bishop_black.png");
        this.allNextPositions = new ArrayList<>();
    }

    public void calculateAllNextPositions() {
        allNextPositions.clear();
        Point2D.Float current = getPosition();
        float x = current.x;
        float y = current.y;

        // Bishop: diagonales
        for (int i = 1; i <= 7; i++) {
            allNextPositions.add(new Point2D.Float(x + i, y + i)); // diagonale haut-droite
            allNextPositions.add(new Point2D.Float(x - i, y + i)); // diagonale haut-gauche
            allNextPositions.add(new Point2D.Float(x + i, y - i)); // diagonale bas-droite
            allNextPositions.add(new Point2D.Float(x - i, y - i)); // diagonale bas-gauche
        }
    }

    @Override
    public boolean isCaptured() {
        return false;
    }

    @Override
    public boolean canMove() {
        return !allNextPositions.isEmpty();
    }

    @Override
    public boolean canCapture() {
        return false;
    }
}
